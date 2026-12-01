package olivecrypto.imps.finservice;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.RespChkTxnData;
import olivecrypto.imps.data.RespPayData;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.util.MessageUtil;

@Service
public class FinRespService {
	
	private final RespPayService respPayService;
	private final RespChkTxnService respChkTxnService;
	private final BulkRespChkTxnService bulkRespChkTxnService;
	private final BulkRespPayService bulkRespPayService;

	public FinRespService(@Nullable RespPayService respPayService, @Nullable RespChkTxnService respChkTxnService,
			@Nullable BulkRespChkTxnService bulkRespChkTxnService, @Nullable BulkRespPayService bulkRespPayService) {
		this.respPayService = respPayService;
		this.respChkTxnService = respChkTxnService;
		this.bulkRespChkTxnService = bulkRespChkTxnService;
		this.bulkRespPayService = bulkRespPayService;
	}

	@Async
	public void processRespPay(RespPay resp, IMPSReqTrace impsReqTrace) {
		RespPayData data=new RespPayData(resp, impsReqTrace);
		impsReqTrace.addNewEntry("RESPPAY_DATA_CREATED");
		if (MessageUtil.TXN_BULKPURPOSE.equals(data.txn.purpose)) {
			bulkRespPayService.process(data);
		} 
		else{
			respPayService.process(data);
		}
		
	}
	
	@Async
	public void processRespChkTxn(RespChkTxn resp, IMPSReqTrace impsReqTrace) {
		RespChkTxnData data=new RespChkTxnData(resp, impsReqTrace);
		impsReqTrace.addNewEntry("RESPCHK_DATA_CREATED");
		if (MessageUtil.TXN_BULKPURPOSE.equals(data.txn.purpose))
			bulkRespChkTxnService.process(data);
		else
			respChkTxnService.process(data);
	}

}
