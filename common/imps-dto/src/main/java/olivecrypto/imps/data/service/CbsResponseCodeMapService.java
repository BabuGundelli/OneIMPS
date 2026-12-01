package olivecrypto.imps.data.service;

import olivecrypto.imps.domain.CBSResponseCode;

public interface CbsResponseCodeMapService {

	default CBSResponseCode find(String rc) {
		return null;
	}

	default void refreshAll() {
		
	}

	default CBSResponseCode findByCbsRc(String rc) {
		return null;
	}

}
