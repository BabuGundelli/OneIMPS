package olivecrypto.imps.common;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.StringUtils;
@Service
@Slf4j
public class UpdateImpsTranLog {

	TranLogService tranLogService;
	
	public UpdateImpsTranLog(TranLogService tranLogService) {
		this.tranLogService = tranLogService;
	}

	public void updateTranlog(IMPSReqTrace impsReqTrace, String rc, String result) {
		try {
			TranLog tranLog = (TranLog)impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			if (tranLog != null) {
				tranLog.setStatus(result);
				tranLog.setResponsecode(rc);
				if(StringUtils.isBlank(tranLog.getFailureReason())) {
					tranLog.setFailureReason(impsReqTrace.failureMsg);
				}
				tranLog = tranLogService.save(tranLog);
				impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception for inward reqpay while updating tranlog ::{}", impsReqTrace.txnId, impsReqTrace.apiName, e);
			impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	
	public void updateTranlog(ReqPayData data, UdirVo vo, String errorcode, String result) {
		try {
			TranLog tranLog = (TranLog)data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			if (tranLog != null) {
				if ("00".equals(errorcode)) {
					tranLog.setStatus(result);
					tranLog.setResponsecode(errorcode);
					tranLog.setIsreversed(true);
					tranLog.setAdjflag(vo.adjFlag);
					tranLog.setAdjcode(vo.adjCode);
				}
				tranLog = tranLogService.save(tranLog);
				data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			}
		} catch (Exception e) {
			log.error("{}::{} Exception for inward reqpay while updating tranlog ::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	
	public void updateTranlog(UdirVo vo, ReqChkTxnData data, String result, String tranRc) {
		try {
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			tranLog.setAdjflag(vo.adjFlag);
			tranLog.setAdjcode(vo.adjCode);
			if(!"UP".equals(vo.respCode))
				tranLog.setAdjremarks(vo.description);
			if (tranRc != null)
				tranLog.setResponsecode(tranRc);
			if (result != null)
				tranLog.setStatus(result);

			tranLog = tranLogService.save(tranLog);
			data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		} catch (Exception e) {
			log.error("{} :: {} Error while updating Tranlog for checkTxn req details:{}", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
		}
	}
}
