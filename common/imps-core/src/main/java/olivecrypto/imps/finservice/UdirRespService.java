package olivecrypto.imps.finservice;

import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;

@Service
public interface UdirRespService {

	default void processRespComplaint(RespComplaint resp, IMPSReqTrace trace) {

	}

	default void processRespChkTxn(RespChkTxn resp, IMPSReqTrace trace) {

	}

}
