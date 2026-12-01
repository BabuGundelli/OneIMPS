package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.AccountsTypeConfig;

public interface AccountsTypeConfigService {
	//axis
	AccountsTypeConfig findBySchemetype(String paramString);
    //axis
	void save(AccountsTypeConfig acTypeConfig);
}
