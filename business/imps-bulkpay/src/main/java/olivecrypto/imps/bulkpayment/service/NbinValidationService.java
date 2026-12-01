package olivecrypto.imps.bulkpayment.service;

import olivecrypto.imps.bulkpayment.exception.ValidationException;

public interface NbinValidationService {
	
	String validateNbinorIFSC(String beneIfsc) throws ValidationException;

}
