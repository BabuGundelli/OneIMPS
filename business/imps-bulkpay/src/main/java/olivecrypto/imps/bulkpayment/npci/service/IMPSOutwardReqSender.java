package olivecrypto.imps.bulkpayment.npci.service;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.PayReqData;

public interface IMPSOutwardReqSender {
    
	void sendToNPCI(PayReqData reqPay);
	
	void sendToNPCIChxTxn(ChkTxnReqData reqChkTxn);
}
