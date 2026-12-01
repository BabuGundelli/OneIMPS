package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.ImpsCustomerAccount;

public interface ImpsCustomerAccountService {
	ImpsCustomerAccount findByMobileNumberAndAccountNumberAndStatus(String mobileNumber, String accountNumber,
			String status);
    //ubi
	ImpsCustomerAccount findByMobileNumberAndMmidAndStatus(String mobileNumber, String mmid, String status);

	void save(ImpsCustomerAccount account);

	void update(ImpsCustomerAccount account);

}
