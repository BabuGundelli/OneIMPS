package olivecrypto.imps.service;

import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;


public interface EnquiryService {

	default void processP2AEnquiry(P2AEnquiryRequest p2aRequest) {
		
	}

	default void processP2PEnquiry(P2PEnquiryRequest p2pRequest) {
		
	}

}
