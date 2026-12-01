package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CustomerAccountInfo;

public interface CustomerAccountInfoService {
	//axis
	CustomerAccountInfo findByMobileNumberAndMMID(String mobileNumber, String mmid, String status);
    //axis
	void save(CustomerAccountInfo custAccInfo);

}
