package olivecrypto.imps.bulkpayment.service;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.Result;

public interface XmlConverterService {
	
	public PayReqData createPayReqDataObj(PaymentRequest paymentRequest, String stan, String rrn, Result result);
	
	public ChkTxnReqData createChkTxnRequest(TranLogOutward orgTrLog, String stan);
}
