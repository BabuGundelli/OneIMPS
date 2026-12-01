package olivecrypto.imps.checkstatus.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.RespChkTxnData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.fin.resp.service.ChannelResponseService;
import olivecrypto.imps.finservice.RespChkTxnService;
import olivecrypto.imps.serviceImpl.CreateImpsTranLog;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class RespChkTxnServiceImpl implements RespChkTxnService {

	APITraceLogService apiTraceLogService;
	LogReqServerIpAndport ipAndport;
	ChannelResponseService channelResponseService;
	TranLogService tranlogService;
	CreateImpsTranLog dbService;

	public RespChkTxnServiceImpl(ImpsErrorCodeService errorCodeService, NameEnqTranlogService nameEnqTranlogService,
			APITraceLogService apiTraceLogService, LogReqServerIpAndport ipAndport,
			ChannelResponseService channelResponseService, TranLogService tranlogService, CreateImpsTranLog dbService) {
		this.apiTraceLogService = apiTraceLogService;
		this.ipAndport = ipAndport;
		this.channelResponseService = channelResponseService;
		this.tranlogService = tranlogService;
		this.dbService = dbService;
	}

	@Override
	public void process(RespChkTxnData resp) {
		try {
			resp.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			resp.impsReqTrace.custRefId=resp.getTxn().custRef;
			log.info("{} :: {} Processing RespChkTxn from NPCI", resp.impsReqTrace.txnId, resp.impsReqTrace.apiName);
			TranLog tranlog = tranlogService.findBytxnId(resp.getTxn().getOrgTxnId());
			if (tranlog == null) { log.error("{}::{} TranLog not found", resp.impsReqTrace.txnId, resp.impsReqTrace.apiName); return; }		
			TranLog updatedTranLog = dbService.updateTranLog(resp, tranlog);
			if (updatedTranLog != null) {
				tranlog = tranlogService.save(updatedTranLog);
			} else {
				log.error("{} :: {} Failed to update TranLog before saving", resp.impsReqTrace.txnId,resp.impsReqTrace.apiName);
			}
			resp.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			APITraceLog apiTraceLog = validateAPITraceLog(resp);
			channelResponseService.publishChkResponse(apiTraceLog, tranlog, resp);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing RespChkTxnData", resp.impsReqTrace.txnId,resp.impsReqTrace.apiName, e);
			resp.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public APITraceLog validateAPITraceLog(RespChkTxnData resp) {
		List<String> apinameList = Arrays.asList("P2AREQCHKTXN", "P2PREQCHKTXN");
		List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList,
				resp.getTxn().getId(), DateUtil.getDate(resp.getTxn().getTs()));
		APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
		if (apiTraceLog == null)
			log.info("ApiTraceLog Not found for TxnId : {} ApiName : {}", resp.getTxn().getId(), apinameList);
		return apiTraceLog;
	}
}
