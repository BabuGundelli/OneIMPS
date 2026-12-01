package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.Token;

public interface TokenService {
	default Token findById(Long id) {
		return null;
	}
	void save(Token tk);

}
