package olivecrypto.imps.bulkpayment.service;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.vo.IMPSMessage;

@Service
public class MuxServiceImpl implements MuxService {
	ScheduledExecutorService exe=Executors.newSingleThreadScheduledExecutor();
	UpiMUX mux=new UpiMUX(exe);
	public MuxServiceImpl(){
		
	}
	@Override
	public void subscribe(String key, long timeout, ResponseListener rl) {
		mux.subscribe(key, timeout, rl);	
	}
	@Override
	public void publish(IMPSMessage response) {
		 mux.publish(response);
		
	}
	
	
}
