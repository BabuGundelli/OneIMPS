package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.Customer;

public interface CustomerService {
	//axis
	Customer findByCustomerId(String customerId, String status);
    //axis
	Customer findCustomerByMobile(String mobileNumber, String status);
    //axis
	Customer findCustomerByMobile(String mobileNumber);

	void save(Customer cust);

}
