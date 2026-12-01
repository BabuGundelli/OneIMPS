package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.CheckStatus;
/**
 *Bulk OC 132 
 **/
public interface CheckStatusService {
	
	default List<CheckStatus> findByParentRrnAndParentTxnId(String parentRrn, String parentTxnid) {
		return null;
	}
	
	default List<CheckStatus> saveAllChildTranLog(List<CheckStatus> tranLog) {
		return null;
	}
	
	
}
