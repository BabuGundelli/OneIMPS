package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.BulkTranLog;
/**
 *Bulk OC 132 
 **/
public interface BulkTranLogService {

	BulkTranLog saveBulkTranLog(BulkTranLog tranLog);

	BulkTranLog updateTranLog(BulkTranLog tranLog);

	BulkTranLog findByTxnid(String txnid);

	BulkTranLog findByRequestidAndRemittorMobileNumber(String requestId, String remittorMobNum);
}
