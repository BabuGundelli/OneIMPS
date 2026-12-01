package olivecrypto.imps.serviceImpl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.meta.RespValAddService;
import olivecrypto.imps.meta.resp.service.ChannelResponseService;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;

@Service
@Slf4j
public class RespValAddServiceImpl implements RespValAddService {

	NameInquiryDbService dbService;
	NameEnqTranlogService nameEnqTranlogService;
	APITraceLogService apiTraceLogService;
	LogReqServerIpAndport ipAndport;
	ChannelResponseService channelResponseService;

	public RespValAddServiceImpl( NameInquiryDbService dbService,
			ImpsErrorCodeService errorCodeService, NameEnqTranlogService nameEnqTranlogService,
			APITraceLogService apiTraceLogService, LogReqServerIpAndport ipAndport,ChannelResponseService channelResponseService) {
		this.dbService = dbService;
		this.nameEnqTranlogService = nameEnqTranlogService;
		this.apiTraceLogService = apiTraceLogService;
		this.ipAndport = ipAndport;
		this.channelResponseService=channelResponseService;
	}

	@Override
	public void process(RespValAddData resp) {
		try {
			log.info("{} :: {} Processing RespValAddData from NPCI",resp.impsReqTrace.txnId,resp.impsReqTrace.apiName);
			NameEnqTranlog enqTranlog = nameEnqTranlogService.findByTxnid(resp.txn.getId());
			if(enqTranlog==null)log.info("NameEnqTranlog not found for TxnId : {} ",resp.txn.getId());
			resp.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_RESPONSE);
			enqTranlog = dbService.updateNameEnqTranLog(resp, enqTranlog);
			APITraceLog apiTraceLog = validateAPITraceLog(resp);
			boolean txnBefore5Mins = ipAndport.checkApiLogTimeGap(resp.impsReqTrace, apiTraceLog);
			String errCode = null;
			resp.impsReqTrace.addNewEntry("PREPARING RESPONSE FOR CHANNEL");
			channelResponseService.publishNamingEnquiryResponse(apiTraceLog, enqTranlog, resp, txnBefore5Mins, errCode);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing RespValAddData", resp.impsReqTrace.txnId,resp.impsReqTrace.apiName,e);
			resp.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public APITraceLog validateAPITraceLog(RespValAddData resp) {
		List<String> apinameList = Arrays.asList("P2AReqValAdd", "P2PReqValAdd");
		List<APITraceLog> apiTraceLogs = apiTraceLogService.findByApinameAndTxnidAndTxndate(apinameList,resp.txn.getId(), DateUtil.getDate(resp.txn.ts));
		APITraceLog apiTraceLog = apiTraceLogs.isEmpty() ? null : apiTraceLogs.get(0);
		if(apiTraceLog==null)
			log.info("ApiTraceLog Not found for TxnId : {} ApiName : {}",resp.txn.getId(),apinameList);
		return apiTraceLog;
	}

}
