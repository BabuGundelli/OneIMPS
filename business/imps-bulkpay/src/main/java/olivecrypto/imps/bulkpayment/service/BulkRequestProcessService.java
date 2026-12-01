package olivecrypto.imps.bulkpayment.service;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentResponse;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

public interface BulkRequestProcessService {
	
	public void processBulkRequest(PaymentRequest paymentRequest, DeferredResult<PaymentResponse<ResponseBeneDetailsP2A>> result);
}
