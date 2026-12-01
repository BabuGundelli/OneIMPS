package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.SchemeBlocked;

public interface SchemeBlockedService {
	//axis
	SchemeBlocked getBySchemeCode(String schemeCode);

	void save(SchemeBlocked schBlocked);
}
