package olivecrypto.imps.reqpay;

import olivecrypto.imps.data.ReqPayData;
import org.junit.jupiter.api.Test;

class P2APaymentServiceTest {

    @Test
    void testProcessP2APayment() {
        // Anonymous implementation to invoke the default method
        P2APaymentService service = new P2APaymentService() {};
        ReqPayData data = new ReqPayData();

        // Call the method to cover the line
        service.processP2APayment(data);
    }
}
