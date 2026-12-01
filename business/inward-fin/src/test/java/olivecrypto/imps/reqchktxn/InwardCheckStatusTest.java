package olivecrypto.imps.reqchktxn;

import olivecrypto.imps.data.ReqChkTxnData;
import org.junit.jupiter.api.Test;

class InwardCheckStatusTest {

    // Dummy implementation to call default method
    class DummyCheckStatus implements InwardCheckStatus {
    }

    @Test
    void testDefaultMethodCoverage() {
        DummyCheckStatus dummy = new DummyCheckStatus();
        ReqChkTxnData data = new ReqChkTxnData();

        // Just call the default method to cover it
        dummy.processReqChkTxn(data);
    }
}
