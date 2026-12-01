package olivecrypto.imps.finservice;
import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.inwardpayservice.ReqChkTxnService;
import olivecrypto.imps.inwardpayservice.ReqPayService;
import olivecrypto.imps.msg.ReqChkTxn;
import olivecrypto.imps.msg.ReqPay;

@Service
@Slf4j
public class FinRequestService {

	ReqPayService reqPay;
	
	ReqChkTxnService reqChkTxn;
	
	FinRequestService(@Nullable ReqPayService reqPay, @Nullable ReqChkTxnService reqChkTxn){
		this.reqChkTxn = reqChkTxn;
		this.reqPay = reqPay;
	}
	
	@Async
	public void processReqPay(ReqPay req, IMPSReqTrace impsReqTrace) {
		try {
			ReqPayData data = new ReqPayData(req, impsReqTrace);
			reqPay.processReqPay(data);
		} catch (Exception e) {
			log.error("{} : {} Reqpay failed with Exception:{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
		}
	}
	
	@Async
	public void processReqChkTxn(ReqChkTxn chkTxn, IMPSReqTrace impsReqTrace) {
		ReqChkTxnData data = new ReqChkTxnData(chkTxn, impsReqTrace);
		reqChkTxn.processReqChkTxn(data,impsReqTrace);
	}

}