package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.CBSTranlog;

public interface CBSTranlogService {

	CBSTranlog findByTxnid(String txnid);
}
