package olivecrypto.imps.util;

import java.util.Date;

import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.domain.APITraceLog;

@Component
@Slf4j
public class LogReqServerIpAndport {
		
	APITraceLogService apiTraceLogService;
	
	LogReqServerIpAndport(APITraceLogService apiTraceLogService){
		this.apiTraceLogService = apiTraceLogService;
	}
	
	public void logChannelIpAndPort(String ipAndPort, String txnDate, IMPSReqTrace impsReqTrace) {
		try {
			log.info("{} :: {} Storing in ApiTraceLog ",impsReqTrace.txnId,impsReqTrace.apiName);
			impsReqTrace.addNewEntry("STORING IN APITRACELOG");
			APITraceLog  apiTraceLog = new APITraceLog();
			apiTraceLog.setRequestlogtime(new Date());
			apiTraceLog.setServeripport(ipAndPort);
			apiTraceLog.setTxnid(impsReqTrace.txnId);
			apiTraceLog.setApiname(impsReqTrace.apiName);
			apiTraceLog.setStatus(ReqTraceFields.PENDING);
			apiTraceLog.setTxndate(DateUtil.getDate(txnDate));
			apiTraceLogService.save(apiTraceLog);
		} catch (Exception e) {
			log.error("{}::{} Exception while logging channel ip and port:{}", impsReqTrace.apiName, impsReqTrace.txnId, e);
		    impsReqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
		}
	}
	
	public boolean checkApiLogTimeGap(IMPSReqTrace reqTrace, APITraceLog apiTraceLog) {
		Date currentDate = new Date();
		Date createdDate = null;
		if(apiTraceLog !=null) {
			createdDate = apiTraceLog.getRequestlogtime();
		}
		return createdDate != null
		       && Math.abs(currentDate.getTime() - createdDate.getTime()) <= 5 * 60 * 1000;
	}
}
