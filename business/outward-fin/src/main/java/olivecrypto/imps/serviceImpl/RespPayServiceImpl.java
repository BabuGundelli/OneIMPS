package olivecrypto.imps.serviceImpl;

import java.util.Arrays;
import java.util.List;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.RespPayData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.fin.resp.service.ChannelResponseService;
import olivecrypto.imps.finservice.RespPayService;
import olivecrypto.imps.service.CoreBankReversalService;
import olivecrypto.imps.service.SMSSenderService;
import olivecrypto.imps.service.SendResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class RespPayServiceImpl  implements RespPayService{
	
	APITraceLogService apiTraceLogService;
	LogReqServerIpAndport ipAndport;
	ChannelResponseService channelResponseService;
	TranLogService tranlogService;
	CreateImpsTranLog dbService;
	CoreBankReversalService coreBankReversalService;
	SMSSenderService smsSenderService;
	SendResponseService sendResponseService;


	public RespPayServiceImpl(CoreBankReversalService coreBankReversalService,SendResponseService sendResponseService,
			ImpsErrorCodeService errorCodeService,@Nullable SMSSenderService smsSenderService,
			APITraceLogService apiTraceLogService, LogReqServerIpAndport ipAndport,ChannelResponseService channelResponseService,TranLogService tranlogService,CreateImpsTranLog dbService) {
		this.apiTraceLogService = apiTraceLogService;
		this.ipAndport = ipAndport;
		this.channelResponseService=channelResponseService;
		this.tranlogService=tranlogService;
		this.dbService=dbService;
		this.coreBankReversalService=coreBankReversalService;
		this.smsSenderService=smsSenderService;
		this.sendResponseService=sendResponseService;
	}

	@Override
	public void process(RespPayData resp) {
		try {
			resp.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			resp.impsReqTrace.custRefId=resp.getTxn().custRef;
			log.info("{} :: {} Processing RespPayData from NPCI",resp.impsReqTrace.apiName, resp.impsReqTrace.txnId);
			TranLog tranlog = tranlogService.findBytxnId(resp.getTxn().getId());
			if (tranlog == null) { log.error("{}::{} TranLog not found",resp.impsReqTrace.apiName, resp.impsReqTrace.txnId); return; }		
			tranlog = tranlogService.save(dbService.updateTranLog(resp, tranlog));
			resp.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			if (!Arrays.asList("00", "000", "91", "R91", "A91").contains(tranlog.getResponsecode())) {
				log.info("{} :: {} Initiating Reversal as response code is {}",resp.impsReqTrace.apiName, resp.impsReqTrace.txnId,tranlog.getResponsecode());
				resp.impsReqTrace.addNewEntry("DEBIT_REVERSAL_INITIATED");
				coreBankReversalService.processReversal(tranlog);
			}
			sendResponseService.logOutGoingResponse(resp.impsReqTrace);
			//send sms only for P2A and P2P transactions
			if(!"12".equalsIgnoreCase(resp.getRespPay().getTxn().getInitiationMode()))
				smsSenderService.sendSms(resp.impsReqTrace);
			
			APITraceLog apiTraceLog = validateAPITraceLog(resp);
			channelResponseService.publishPaymentResponse(apiTraceLog, tranlog, resp);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing RespPayData",resp.impsReqTrace.apiName, resp.impsReqTrace.txnId,e);
			resp.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public APITraceLog validateAPITraceLog(RespPayData resp) {
		List<String> apinameList = Arrays.asList("P2AREQPAY", "P2PREQPAY","P2AFIRREQPAY");
		List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList,resp.getTxn().getId(), DateUtil.getDate(resp.getTxn().getTs()));
		APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
		if(apiTraceLog==null)
			log.info("ApiTraceLog Not found for TxnId : {} ApiName : {}",resp.getTxn().getId(),apinameList);
		return apiTraceLog;
	}

}
