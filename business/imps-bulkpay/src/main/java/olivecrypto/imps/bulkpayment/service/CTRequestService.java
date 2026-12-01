package olivecrypto.imps.bulkpayment.service;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiResponse;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

public interface CTRequestService {
	
	void processCS(CheckStatusApiRequest ctApiRequest, DeferredResult<CheckStatusApiResponse<ResponseBeneDetailsP2A>> dr);
}
