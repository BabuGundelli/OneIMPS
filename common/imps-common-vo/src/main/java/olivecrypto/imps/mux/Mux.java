package olivecrypto.imps.mux;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import org.jpos.space.LocalSpace;
import org.jpos.space.SpaceListener;
import org.jpos.space.TSpace;

public class Mux implements SpaceListener {
	protected LocalSpace<String,Message> sp;
    protected String in, out1; 
    private LocalSpace<String, Object> isp; // internal space
 
    long lastTxn = 0L;
    ScheduledExecutorService exe;
    public Mux (ScheduledExecutorService exe) {
        super ();
        this.exe=exe;
        initService();
    }
    public void initService (){
        sp        = new TSpace<String,Message>();
        isp       = new TSpace<String, Object>();
        in        = "in";
        //out       = "out";
        sp.addListener(in, this);
    }
    public void publish(Message response){
    	sp.out(in, response);
    }
      

    public void notify (Object ks, Object value) {
    	sp.inp((String)ks);
         	Message m = (Message) value;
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

    protected void processUnhandled (Message m) {
      //Delayed responses
    	//Dump stack trace...
//    	System.out.println("Unhandled.."+m);
    	
    	 
    }
    
    public static class AsyncRequest implements Runnable {
        ResponseListener rl;
        String key;
        ScheduledFuture<?> future;
        public AsyncRequest (ResponseListener rl, String key) {
            super();
            this.rl = rl;
            this.key = key;
        }
        public void setFuture(ScheduledFuture<?> future) {
            this.future = future;
        }
        public void responseReceived (Message response) {
            if (future == null || future.cancel(false))
                rl.responseReceived (response);
        }
        public void run() {
            rl.expired();
        }
    }

}