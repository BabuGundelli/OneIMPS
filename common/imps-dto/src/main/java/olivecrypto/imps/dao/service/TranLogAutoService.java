package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.TranLogAuto;

public interface TranLogAutoService {
    //axis
	TranLogAuto save(TranLogAuto tranLogAuto);
	//axis
	TranLogAuto findByOrgTxnidAndTxnid(String orgTxnId, String txnid);
	//axis
	TranLogAuto findByOrgRrnAndTxnid(String orgRrn,String txnid);

	
}
