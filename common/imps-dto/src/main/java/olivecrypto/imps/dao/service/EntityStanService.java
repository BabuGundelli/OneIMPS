package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.EntityStan;

public interface EntityStanService {
    //axis & ubi
	EntityStan findByEntityType(String entityType);
    //axis
	long getNextStanValue(String entityType);
    //axis
	long getNextNewStanValue(String entityType);

	default String getCCNextVal() {
		return null;
	}

	void save(EntityStan eStan);
	
}
