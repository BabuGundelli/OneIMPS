package olivecrypto.imps.bulkpayment.service;

import olivecrypto.imps.bulkpayment.vo.IMPSMessage;

public interface ResponseListener<T> {
    void responseReceived (IMPSMessage msg);
    void expired ();
}