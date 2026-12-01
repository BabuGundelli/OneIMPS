package olivecrypto.imps.reqpay;

import olivecrypto.imps.data.ReqPayData;

public interface P2APaymentService {

	default void processP2APayment(ReqPayData data) {
	}

}
