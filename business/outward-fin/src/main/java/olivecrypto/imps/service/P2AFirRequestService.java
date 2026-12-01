package olivecrypto.imps.service;

import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;

public interface P2AFirRequestService {

	 void processP2AFirReqPay(P2AOutwardRequest request, DeferredResult<P2FirResponse> dr);

}
