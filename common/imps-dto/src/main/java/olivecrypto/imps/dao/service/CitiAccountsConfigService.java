package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CitiAccountsConfig;

public interface CitiAccountsConfigService {
	//axis
	CitiAccountsConfig findByAccountnumber(String accountnumber);
    //axis
	void save(CitiAccountsConfig citiAccConfig);

}
