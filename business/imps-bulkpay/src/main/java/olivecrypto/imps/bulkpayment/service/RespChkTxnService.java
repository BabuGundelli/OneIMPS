package olivecrypto.imps.bulkpayment.service;

import olivecrypto.imps.bulkpayment.api.ChkTxnRespData;

public interface RespChkTxnService {
	
	void processP2ARespChkTxn(ChkTxnRespData chkTxnRespData);
}
