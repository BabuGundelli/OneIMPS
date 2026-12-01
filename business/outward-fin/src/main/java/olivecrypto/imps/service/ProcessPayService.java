package olivecrypto.imps.service;

import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;

public interface ProcessPayService {

	default void P2AOnUsRequest(P2AOutwardRequest req) {

	}

	default void P2AOffUsRequest(P2AOutwardRequest req) {

	}

	default void P2POnUsRequest(P2POutwardRequest req) {

	}

	default void P2POffUsRequest(P2POutwardRequest req) {

	}

	default void P2AFIRRequest(P2AOutwardRequest req) {

	}

}
