package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CumulativeLimits;

public interface CumulativeLimitsService {
	//axis
	CumulativeLimits findByAccountnumber(String accountnumber);
    //axis
	void save(CumulativeLimits climits);
}
