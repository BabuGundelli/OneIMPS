package olivecrypto.imps.bulkpayment.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.api.ChkTxnRespData;
import olivecrypto.imps.bulkpayment.api.PayRespData;
import olivecrypto.imps.bulkpayment.vo.IMPSMessage;

@Service
public class RespChkTxnServiceImpl implements RespChkTxnService {
	
	Logger log = LoggerFactory.getLogger(this.getClass());	
	
	@Autowired
	MuxService mux;
	
	@Override
	@Async(value="inRespChk")
	public void processP2ARespChkTxn(ChkTxnRespData chkTxnRespData) {
		
		String txnId = chkTxnRespData.getTxnid();
		log.info("{} - RespChkTxn received, for rrn :: {}", txnId, chkTxnRespData.getRrn());
		IMPSMessage<PayRespData> msg = new IMPSMessage<>(txnId, chkTxnRespData);
		mux.publish(msg);
		
	}

}
