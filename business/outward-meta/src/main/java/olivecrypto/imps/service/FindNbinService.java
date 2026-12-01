package olivecrypto.imps.service;

import olivecrypto.imps.p2A.P2ANamingInquiryRequest;

public interface FindNbinService {

	default boolean findNbin(P2ANamingInquiryRequest req) {
		return false;
	}

}
