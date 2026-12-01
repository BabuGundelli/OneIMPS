package olivecrypto.imps.bulkpayment.service;

import java.util.List;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.RequestLog;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiResponse;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentResponse;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

public interface ProcessBulkTransactionHandler {
	public void process(PaymentRequest paymentRequest, List<TranLogOutward> tranLog, TranLogOutward tranLogCbsReq, PayReqData reqPay, RemitterVo remiVo, List<RequestLog> validationFailVo, DeferredResult<PaymentResponse<ResponseBeneDetailsP2A>> dr) throws ImpsException;
	public void processChkTxn(List<TranLogOutward> trLogList, CheckStatusApiRequest ctApiRequest, ChkTxnReqData chkTxnRequest, DeferredResult<CheckStatusApiResponse<ResponseBeneDetailsP2A>> dr);
}
