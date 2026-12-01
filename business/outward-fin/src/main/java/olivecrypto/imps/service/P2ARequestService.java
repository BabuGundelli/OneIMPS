package olivecrypto.imps.service;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;

public interface P2ARequestService {

	void processP2AReqPay(P2AOutwardRequest request, DeferredResult<P2AResponse> dr);
	
	void processP2AReqChkTxn(P2ACheckStatus request, DeferredResult<P2AResponse> dr);
	
}
