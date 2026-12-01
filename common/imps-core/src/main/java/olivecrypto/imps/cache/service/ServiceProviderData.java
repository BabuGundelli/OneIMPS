package olivecrypto.imps.cache.service;

import java.util.List;

public interface ServiceProviderData {

	default List<Object> findServiceProvider(String mspId) {
		return null;
	}
	
	default Object getServiceProvider(String mspId) {
		return null;
	}

	default List<Object> getAllServiceProvoders(){
		return null;
	}

}
