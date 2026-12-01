package olivecrypto.imps.finservice;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.inwardpayservice.ReqChkTxnService;
import olivecrypto.imps.udir.ReqChkTxn;
import olivecrypto.imps.udir.ReqComplaint;

@Service
@Slf4j
public class UdirRequestService {
	
	ReqChkTxnService reqChkTxn;
	
	UdirRequestService(@Nullable ReqChkTxnService reqChkTxn){
		this.reqChkTxn = reqChkTxn;
	}
	
	
	@Async
	public void processUdirReqChkTxn(ReqChkTxn chkTxn, IMPSReqTrace impsReqTrace) {
		ReqChkTxnData data = new ReqChkTxnData(chkTxn, impsReqTrace);
		reqChkTxn.processUdirReqChkTxn(data,impsReqTrace);
	}

	public void processComplaintAsBank(ReqComplaint req) {
	}
}
