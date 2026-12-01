package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.ExternalCbsTranlog;

public interface ExternalCbsTranlogService {
	ExternalCbsTranlog findByTxnidAndPtype(String txnid, String ptype);
    //ubi
	ExternalCbsTranlog save(ExternalCbsTranlog cbsTranlog);

	void update(ExternalCbsTranlog cbsTranlog);
}
