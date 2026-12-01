package olivecrypto.imps.udir.service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.udir.ReqComplaint;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;

public interface CommonUdirService {

	default void storeComplaint(ReqComplaint req, String txnid, IMPSReqTrace trace) {
		
	}

	default void updateComplaint(RespComplaint resp) {
	}

	default void updateRespCompStatusDetails(RespComplaint resp, TranLog tranlog) {

	}

	default void updateChkStatusDetails(RespChkTxn respChkTxn, TranLog tranlog) {

	}

}
