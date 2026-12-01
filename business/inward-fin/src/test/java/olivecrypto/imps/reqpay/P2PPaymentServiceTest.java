package olivecrypto.imps.reqpay;

import olivecrypto.imps.data.ReqPayData;
import org.junit.jupiter.api.Test;

class P2PPaymentServiceTest {

    @Test
    void testProcessP2PPayment() {
        // Anonymous implementation to invoke the default method
        P2PPaymentService service = new P2PPaymentService() {};
        ReqPayData data = new ReqPayData();

        // Simply call the method to cover the line
        service.processP2PPayment(data);
    }
}
