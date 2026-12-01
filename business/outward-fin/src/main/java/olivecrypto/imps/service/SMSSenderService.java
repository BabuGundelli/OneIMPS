package olivecrypto.imps.service;

import org.springframework.scheduling.annotation.Async;

import olivecrypto.imps.common.IMPSReqTrace;

public interface SMSSenderService {
	
	@Async
	default void sendSms(IMPSReqTrace impsReqTrace ) {
		
	}
}
