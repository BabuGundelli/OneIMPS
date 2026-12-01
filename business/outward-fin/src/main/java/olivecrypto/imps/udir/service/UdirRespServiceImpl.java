package olivecrypto.imps.udir.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.fin.resp.service.ChannelResponseService;
import olivecrypto.imps.finservice.UdirRespService;
import olivecrypto.imps.service.CreateTranLogAutoService;
import olivecrypto.imps.service.MessageCache;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;

@Service
@Slf4j
public class UdirRespServiceImpl implements UdirRespService{

	CommonUdirService commonUdirService;
	TranLogService tranLogService;
	APITraceLogService apiTraceLogService;
	LogReqServerIpAndport ipAndport;
	ChannelResponseService channelResponseService;
	CreateTranLogAutoService autoTranLogService;
	MessageCache<Object> cache;
	
	public UdirRespServiceImpl(CommonUdirService commonUdirService, TranLogService tranLogService,CreateTranLogAutoService autoTranLogService,
			APITraceLogService apiTraceLogService, LogReqServerIpAndport ipAndport,ChannelResponseService channelResponseService,MessageCache<Object> cache) {
		this.commonUdirService = commonUdirService;
		this.tranLogService = tranLogService;
		this.apiTraceLogService = apiTraceLogService;
		this.ipAndport = ipAndport;
		this.channelResponseService=channelResponseService;
		this.autoTranLogService=autoTranLogService;
		this.cache=cache;
		
	}
	
	@Async
	@Override
	public void processRespComplaint(RespComplaint resp, IMPSReqTrace trace) {
		try {
			trace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			TranLog tranlog =(TranLog)cache.get(trace.txnId);
			if (tranlog == null) { log.error("{}::{} TranLog not found",trace.txnId,trace.apiName); return; }		
			autoTranLogService.updateUdirReqInTranLogAuto(resp, trace);
			trace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			APITraceLog apiTraceLog = validateAPITraceLog("RAISECOMPLAINT",resp.getTxn().getId(),resp.getTxn().getTs());
			commonUdirService.updateRespCompStatusDetails(resp,tranlog);
			commonUdirService.updateComplaint(resp);
			channelResponseService.publishUdirComplaintResponseForChannel(apiTraceLog, tranlog,resp, trace);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing RespComplaint", trace.txnId, trace.apiName, e);
			trace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	
    @Override
    @Async
	public void processRespChkTxn(RespChkTxn resp, IMPSReqTrace trace) {
    	try {
    		trace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			String txnId = cache.get(trace.txnId+":txnId") != null ? (String) cache.get(trace.txnId+":txnId") : trace.txnId;
			TranLog tranlog =(TranLog)cache.get(trace.txnId+":tranlog");
			if (tranlog == null) { log.error("{}::{} TranLog not found",trace.txnId,trace.apiName); return; }		
			trace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			APITraceLog apiTraceLog = validateAPITraceLog("UDIRREQCHKTXN",txnId,resp.getTxn().getTs());
			autoTranLogService.updateUdirRespCHkTxnInTranLogAuto(resp, trace);
			commonUdirService.updateChkStatusDetails(resp,tranlog);
			channelResponseService.PublishUdirChkResponseForChannel(apiTraceLog, tranlog, resp, trace,txnId);
    	}catch(Exception e) {
    		log.error("{} :: {} Exception while processing RespChkTxn", trace.txnId, trace.apiName, e);
			trace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
    	}
	}
	
	public APITraceLog validateAPITraceLog(String apiName, String txnId, String ts) {
		List<String> apinameList = Arrays.asList(apiName);
		List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList,txnId, DateUtil.getDate(ts));
		APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
		if(apiTraceLog==null)
			log.info("ApiTraceLog Not found for TxnId : {} ApiName : {}",txnId,apinameList);
		return apiTraceLog;
	}

}
