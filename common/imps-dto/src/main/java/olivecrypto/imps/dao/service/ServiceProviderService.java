
package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.ServiceProvider;

public interface ServiceProviderService {
    //ubi
	default List<ServiceProvider> findByMSPId(String mspID){
		return null;
	}
	//axis
	ServiceProvider getByMSPId(String mspID);
    
	ServiceProvider getByMSPIdSourceIp(String mspID, String sourceIp);

	void save(ServiceProvider sp);
	//axis & ubi
	List<ServiceProvider> findAll();

	default ServiceProvider getByMobileNoMMid(String mobileNo, String mmid) {
		return null;
	}
}
