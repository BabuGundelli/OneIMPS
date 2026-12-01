package olivecrypto.imps.service;

import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.udir.ReqChkTxnStatus;

public interface UdirChkStatusValidationService {

	default void validateReqlegRegxCheckStatus(ReqChkTxnStatus req) throws IMPSException{
	}

	default void validateReqChk(ReqChkTxnStatus req) throws IMPSException {

	}
}
