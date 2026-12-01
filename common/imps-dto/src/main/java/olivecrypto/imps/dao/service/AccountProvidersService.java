package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.AccountProviders;

public interface AccountProvidersService {
    //axis
	AccountProviders findByNbin(String nbin);
    //axis
	AccountProviders findByIfsc(String ifsc);
    //axis & ubi
	void save(AccountProviders ap);
	
	default List<AccountProviders> findByNbinAndActive(String nbin, String active){
		return null;	
	}
	//PNB
	default AccountProviders findTop1ByNbinAndActive(String nbin, String active){
		return null;	
	}
}
