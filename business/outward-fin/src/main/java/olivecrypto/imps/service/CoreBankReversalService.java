package olivecrypto.imps.service;

import olivecrypto.imps.domain.TranLog;

public interface CoreBankReversalService {
	
	default void processReversal(TranLog tranLog) {
		
	}

}
