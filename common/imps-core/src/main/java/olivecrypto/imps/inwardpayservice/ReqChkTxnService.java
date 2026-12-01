package olivecrypto.imps.inwardpayservice;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;

public interface ReqChkTxnService {

	default void processReqChkTxn(ReqChkTxnData data, IMPSReqTrace impsReqTrace) {

	}

	default void processUdirReqChkTxn(ReqChkTxnData data, IMPSReqTrace impsReqTrace) {

	}
}
