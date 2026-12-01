package olivecrypto.imps.service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;

public interface CummulativeLimitService {
	default void cummulativeValidation(TranLog tranlog, IMPSReqTrace trace) throws IMPSException {
		
	}
	/**
	 * This Cumulative update method will use for UBI
	 * */
	default void updateCumulativeLimits(TranLog tranLog, String rc, IMPSReqTrace impsReqTrace) {

	}

}
