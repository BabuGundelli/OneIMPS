package olivecrypto.imps.service;

import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.udir.RaiseComplaint;

public interface RaiseComplaintValidationService {
	
	default void validateReqlegRegxRaiseCompliant(RaiseComplaint req) throws IMPSException{
	}
	
	default void validateRequest(RaiseComplaint req) throws IMPSException {
		
	}



}
