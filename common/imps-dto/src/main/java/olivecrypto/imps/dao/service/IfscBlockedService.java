package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.IfscBlocked;

public interface IfscBlockedService {
	//axis
	void save(IfscBlocked ifscBlocked);
	//axis
	IfscBlocked findByIfsc(String ifsc);
}
