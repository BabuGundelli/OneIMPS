package olivecrypto.imps.reqchktxn;

import olivecrypto.imps.data.ReqChkTxnData;

public interface InwardUdirCheckStatus {

	default void processAutoUpdateStatusCheck(ReqChkTxnData data) {
	}

	default void processUdirDisputeReqChktxn(ReqChkTxnData data) {
		
	}
}
