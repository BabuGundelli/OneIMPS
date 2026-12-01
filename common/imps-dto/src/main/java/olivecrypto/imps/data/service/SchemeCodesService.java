package olivecrypto.imps.data.service;

import olivecrypto.imps.domain.IMPSSchemeCodes;

public interface SchemeCodesService {

	default void refreshAll() {
	}

	default IMPSSchemeCodes getBySchemeCode(String schemeCode, String txnType, String action) {
		return null;
	}
}
