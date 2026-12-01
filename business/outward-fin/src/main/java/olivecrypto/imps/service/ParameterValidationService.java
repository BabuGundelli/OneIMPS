package olivecrypto.imps.service;

import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.util.IMPSValidationException;

public interface ParameterValidationService {
	/**
	 * if true continue the process otherwise declining with perticular responsecode
	 */
	default boolean parameterValidationP2AReqPay(P2AOutwardRequest req) throws  IMPSValidationException, IMPSException {

		return false;
	}

	default void validateDatabeforeReqLogCapture(P2AOutwardRequest req) throws IMPSException, IMPSValidationException{
		
	}
	/**
	 * if true continue the process otherwise declining with perticular responsecode
	 */
	default boolean parameterValidationP2PReqPay(P2POutwardRequest req) throws IMPSValidationException, IMPSException {

		return false;
	}
	
	default void validateFIRDatabeforeReqLogCapture(P2AOutwardRequest req) {
		
	}
	/**
	 * if true continue the process otherwise declining with perticular responsecode
	 */
	default boolean parameterValidationP2AFirReqPay(P2AOutwardRequest req) throws IMPSValidationException, IMPSException {

		return false;
	}

	default void parameterValidationP2AcheckStatus(P2ACheckStatus req) throws IMPSException{
		
	}
   default boolean parameterValidationP2PcheckStatus(P2PCheckStatus req) throws IMPSException{
		return false;
	}
}
