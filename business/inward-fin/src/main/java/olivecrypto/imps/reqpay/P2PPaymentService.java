package olivecrypto.imps.reqpay;
import olivecrypto.imps.data.ReqPayData;

public interface P2PPaymentService {

	default void processP2PPayment(ReqPayData data) {
	}

}