package olivecrypto.imps.service;

import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;

public interface ProcessNamingInquiryReqService {

	default void processNamingInquiryRequest(P2ANamingInquiryRequest req) {
		
	}
	default void processNamingInquiryRequest(P2PNamingEnquiryRequest req) {
		
	}
	
}
