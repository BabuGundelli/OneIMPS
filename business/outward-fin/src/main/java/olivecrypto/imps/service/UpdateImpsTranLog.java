package olivecrypto.imps.service;

import java.util.Arrays;

import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class UpdateImpsTranLog {
	
	TranLogService tranLogService;
    public UpdateImpsTranLog(TranLogService tranLogService) {
    	this.tranLogService=tranLogService;
    }

	public void updateTranLog(IMPSReqTrace trace, String rc) {
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
		if (!Arrays.asList("00", "000", "91", "R91", "A91").contains(rc)) {
			trace.addNewEntry("CBS_FAILED");
			tranLog.setStatus(ReqTraceFields.FAILURE);
		}else if(ResultCode.APPROVED.equals(rc) || "000".equals(rc)) {
			tranLog.setStatus(ReqTraceFields.SUCCESS);
		}
	}
	
}
