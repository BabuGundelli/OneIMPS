package olivecrypto.imps.bulkpayment.service;

import java.math.BigDecimal;
import java.util.List;

import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.CheckStatusOutward;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.Result;

public interface TranLogCreationService {
	public List<TranLogOutward> prepareTranLogOutwardwithPayReqData(PayReqData req, PaymentRequest channelRequest, TranLogOutward tranLogForCbsReq) throws ImpsException;
	
	public TranLogOutward prepareTranLogForCbsReq(PayReqData req, PaymentRequest channelRequest, Result result) throws ImpsException;
	
	public TranLogOutward prepareTranLogForCbsRevReq(String creditAcNum, TranLogOutward trLogOutwatd, BigDecimal totalRevAmt, Long failBeneCount);
	
	public List<CheckStatusOutward> prepareChkTxnLog(List<TranLogOutward> previousTranLog);
}
	