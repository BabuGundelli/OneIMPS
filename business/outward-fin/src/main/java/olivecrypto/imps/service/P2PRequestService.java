package olivecrypto.imps.service;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;

public interface P2PRequestService {


	void processP2PReqPay(P2POutwardRequest request, DeferredResult<P2PResponse> dr);

	void processP2PReqChkeckStatus(P2PCheckStatus request, DeferredResult<P2PResponse> dr);
}
