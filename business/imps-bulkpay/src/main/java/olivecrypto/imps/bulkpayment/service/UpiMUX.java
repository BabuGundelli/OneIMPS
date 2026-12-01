package olivecrypto.imps.bulkpayment.service; 
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.jpos.iso.ISOUtil;
import org.jpos.space.LocalSpace;
import org.jpos.space.SpaceListener;
import org.jpos.space.TSpace;

import olivecrypto.imps.bulkpayment.vo.IMPSMessage;


/**
 *  Conver this as MessageService and inject the service.
 *  exe to be shutdown or use common Scheduler service
 */ 
public class UpiMUX implements SpaceListener 
{
    protected LocalSpace<String,IMPSMessage> sp;
    protected String in, out1; 
    private LocalSpace<String, Object> isp; // internal space
   
    long lastTxn = 0L;
    ScheduledExecutorService exe;
    public UpiMUX (ScheduledExecutorService exe) {
        super ();
        this.exe=exe;
        initService();
    }
    public void initService (){
        sp        = new TSpace<String,IMPSMessage>();
        isp       = new TSpace<String, Object>();
        in        = "in";
        //out       = "out";
        sp.addListener(in, this);
    }
    public void publish(IMPSMessage response){
    	sp.out(in, response);
    }
      

    public void notify (Object ks, Object value) {
    		sp.inp((String)ks);
    		IMPSMessage m = (IMPSMessage) value;
                String key = m.getKey();
                String req = key + ".req";
                Object r = isp.inp (req);
                if (r != null) {
                    if (r instanceof AsyncRequest) {
                        ((AsyncRequest) r).responseReceived (m);
                    } else {
                        isp.out (key, m);
                    }
                    return;
                }
             processUnhandled (m);
    }
 
    public void subscribe (String key, long timeout, ResponseListener rl){
        String req = key + ".req";
        if (isp.rdp (req) != null)
           throw new RuntimeException("Duplicate key '" + req + "' detected.");
        
        AsyncRequest ar = new AsyncRequest (rl,key);
        synchronized (ar) {
            if (timeout > 0)
                ar.setFuture(exe.schedule(ar, timeout, TimeUnit.MILLISECONDS));
        }
        isp.out (req, ar, timeout);    
    }
    public long getLastTxnTimestampInMillis() {
        return lastTxn;
    }
    public long getIdleTimeInMillis() {
        return lastTxn > 0L ? System.currentTimeMillis() - lastTxn : -1L;
    }

    protected void processUnhandled (IMPSMessage m) {
      //Delayed responses
    	//Dump stack trace...
    	System.out.println("Unhandled.."+m);
    	
    	 
    }
    
    public static class AsyncRequest implements Runnable {
        ResponseListener rl;
        String key;
        ScheduledFuture<?> future;
        ExecutorService exes=Executors.newCachedThreadPool();
        public AsyncRequest (ResponseListener rl, String key) {
            super();
            this.rl = rl;
            this.key = key;
        }
        public void setFuture(ScheduledFuture<?> future) {
            this.future = future;
        }
        public void responseReceived (IMPSMessage response) {
            if (future == null || future.cancel(false)){
            	 exes.submit(new Runnable() {
     				
     				@Override
     				public void run() {
     					rl.responseReceived (response);
      				}
     			});
                 	
            	 
            }
        }
        public void run() {
            rl.expired();
        }
    }
    public static void main(String[] args) {
    	ScheduledExecutorService exe=Executors.newSingleThreadScheduledExecutor();
		UpiMUX mux=new UpiMUX(exe);
		
	 		String  k1= "1"; 
		String  k2= "2"; 
	 	 
		ResponseListener rl=new ResponseListener() {
		 	@Override
			public void responseReceived(IMPSMessage resp) {
				System.out.println("Got Response:"+resp.getKey());
		 	}
	 		@Override
			public void expired() {
	 	        System.out.println("Expired:");		
			}
		};
		mux.subscribe(k1,3000L,rl);
		mux.subscribe(k2,3000L,rl);
 		mux.publish(new IMPSMessage("2","GOT RESP"));
		mux.publish(new IMPSMessage("3","GOT RESP"));
		/*
		 * Will RxJava providing same functionality>>>>?????
		 */
	    ISOUtil.sleep(500000);
	    exe.shutdown();
	}
}
