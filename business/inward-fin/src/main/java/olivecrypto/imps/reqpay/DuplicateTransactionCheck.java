package olivecrypto.imps.reqpay;

import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.exception.IMPSException;

public interface DuplicateTransactionCheck {

	void checkDuplicateTxn(ReqPayData data) throws IMPSException;
}
