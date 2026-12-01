package olivecrypto.imps.service;

import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;

public interface NamingEnquiryService {

	default void processP2ANamingInquiry(P2ANamingInquiryRequest p2aRequest) {
		
	}

	default void processP2PNamingInquiry(P2PNamingEnquiryRequest p2pNamingEnquiryRequest) {
		
	}

}
