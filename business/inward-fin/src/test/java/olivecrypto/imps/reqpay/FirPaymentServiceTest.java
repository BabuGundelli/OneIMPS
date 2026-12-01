package olivecrypto.imps.reqpay;

import olivecrypto.imps.data.ReqPayData;
import org.junit.jupiter.api.Test;

class FirPaymentServiceTest {

    @Test
    void testProcessFirTransaction() {
        // Create a dummy implementation to call the default method
        FirPaymentService service = new FirPaymentService() {};
        ReqPayData data = new ReqPayData();
        
        // Just call the method to cover the line
        service.processFirTransaction(data);
    }
}
