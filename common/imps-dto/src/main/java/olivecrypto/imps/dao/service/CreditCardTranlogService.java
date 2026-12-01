package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CreditCardTranlog;

public interface CreditCardTranlogService {
	//axis
	CreditCardTranlog findByRrn(String rrn);
    //axis
	void save(CreditCardTranlog ccTranlog);
}
