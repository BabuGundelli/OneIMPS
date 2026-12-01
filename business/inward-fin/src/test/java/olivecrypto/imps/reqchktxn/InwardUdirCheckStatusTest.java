package olivecrypto.imps.reqchktxn;

import org.junit.jupiter.api.Test;

import olivecrypto.imps.data.ReqChkTxnData;

class InwardUdirCheckStatusTest {

    @Test
    void defaultMethodsAreNoOps() {
        InwardUdirCheckStatus status = new InwardUdirCheckStatus() {
        };
        ReqChkTxnData data = new ReqChkTxnData();

        status.processAutoUpdateStatusCheck(data);
        status.processUdirDisputeReqChktxn(data);
    }
}
