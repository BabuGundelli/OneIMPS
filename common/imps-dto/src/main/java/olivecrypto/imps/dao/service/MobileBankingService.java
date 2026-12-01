package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.MobileBanking;

public interface MobileBankingService {
	public boolean isDuplicateTransaction(String transationID, String userName);

	void save(MobileBanking banking);

	void update(MobileBanking banking);
}
