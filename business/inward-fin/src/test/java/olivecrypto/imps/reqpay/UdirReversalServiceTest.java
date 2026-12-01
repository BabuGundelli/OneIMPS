package olivecrypto.imps.reqpay;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.common.TestDataFactory;

class UdirReversalServiceTest {

    @Test
    void defaultMethodIsNoOp() {
        UdirReversalService service = new UdirReversalService() {
        };

        service.processUdirReqPayReversal(TestDataFactory.reqPayData("ACCOUNT"));
    }
}
