package olivecrypto.imps.reqpay;

import olivecrypto.imps.data.ReqPayData;

public interface FirPaymentService {

	default void processFirTransaction(ReqPayData data) {
	}

}
