package olivecrypto.imps.service;

import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;

public interface ProcessEnquiryReq {

	default void processP2AEnquiryRequest(P2AEnquiryRequest req) {
		
	}

	default void processP2PEnquiryRequest(P2PEnquiryRequest req) {
		
	}

}
