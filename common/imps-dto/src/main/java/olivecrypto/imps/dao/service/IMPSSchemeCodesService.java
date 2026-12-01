package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.IMPSSchemeCodes;

public interface IMPSSchemeCodesService {

	default IMPSSchemeCodes getByschemecode(String schemeCode, String txnType, String action) {
		return null;
	}
	
	default List<IMPSSchemeCodes> findAll() {
		return null;
	}
}
