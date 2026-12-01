package olivecrypto.imps.meta.resp.service;

import java.util.Date;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtils;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ChannelResponseService extends PublishResponseService{
	
	ImpsErrorCodeService errorCodeService;
	APITraceLogService apiTraceLogService;
	ChannelConnector channelConnector;
	

	public ChannelResponseService(ImpsErrorCodeService errorCodeService, APITraceLogService apiTraceLogService,
			ChannelConnector channelConnector) {
		this.errorCodeService = errorCodeService;
		this.apiTraceLogService = apiTraceLogService;
		this.channelConnector = channelConnector;
	}

	public void publishNamingEnquiryResponse(APITraceLog apiTraceLog,NameEnqTranlog enqTranlog,RespValAddData resp,boolean txnBefore5Mins,String errCode) {	
		log.info("{} :: {} Preparing RespValAdd for channel",resp.txn.getId(),resp.impsReqTrace.apiName);
		String result=null;
		if ((apiTraceLog != null) && txnBefore5Mins && "P2AO".equalsIgnoreCase(enqTranlog.getTranInfo())) {
			P2AResponse p2aResp = new P2AResponse();
			p2aResp.setBeneficiaryActype(enqTranlog.getBeneficiaryacctype());
			p2aResp.setRemitteraccno(enqTranlog.getRemittorAccountNumber());
			p2aResp.setRemitterIfsc(enqTranlog.getRemmiterifsc());
			p2aResp.setRemitterName(enqTranlog.getRemittorName());
			if (enqTranlog.getBeneName() != null)
				p2aResp.setBeneficiaryName(enqTranlog.getBeneName());
			p2aResp.setRequestid(enqTranlog.getRequestId());
			p2aResp.setRrn(resp.txn.getCustRef());
			p2aResp.setTxnDate(DateUtils.apiresptxndate(enqTranlog.getTxnDate().toString()));
			p2aResp.setTxnId(resp.txn.getId());
			p2aResp.setBeneficiaryName(resp.resp.getMaskName());
			if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult().name())) {
				p2aResp.setRc(ResultCode.APPROVED);
				result=reason(ResultCode.APPROVED);
				p2aResp.setResult(result);
				resp.impsReqTrace.responsecode=ResultCode.APPROVED;
			} else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult().name())) {
				ImpsErrorCode channelRc = errorCodeService.findByNpciRc(resp.getResp().getErrCode());
				p2aResp.setRc(channelRc == null ? ResultCode.INVALID_TRANSACTION : channelRc.getChannelRc());
				result=reason(channelRc == null ? ResultCode.INVALID_TRANSACTION : channelRc.getChannelRc());
				p2aResp.setResult(result);
				resp.impsReqTrace.responsecode=channelRc == null ? ResultCode.INVALID_TRANSACTION : channelRc.getChannelRc();
			} else {
				p2aResp.setRc(ResultCode.ISSUER_INOPERATIVE);
				result=reason(ResultCode.ISSUER_INOPERATIVE);
				p2aResp.setResult(result);
				resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
			}
			apiTraceLog.setStatus(p2aResp.result);
			apiTraceLog.setResponsecode(p2aResp.getRc());
			apiTraceLog.setResponselogtime(new Date());
			String uri = "http://" + apiTraceLog.getServeripport()+"/outwardMeta/P2ARespValAdd/txnId:" + resp.txn.id;
			resp.impsReqTrace.addNewEntry("SENDING RESPONSE TO CHANNEL");
			log.info("sending ValAdd response to channel url::{}", uri);
			apiTraceLogService.save(apiTraceLog);
			resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			channelConnector.postRequest(uri, p2aResp);
			resp.impsReqTrace.log();

		} else if ((apiTraceLog != null) && txnBefore5Mins && "P2PO".equalsIgnoreCase(enqTranlog.getTranInfo())) {
			P2PResponse p2pResp = new P2PResponse();
			p2pResp.setBeneMmid(enqTranlog.getBeneMMID());
			p2pResp.setRemitterMmid(enqTranlog.getRemittorMMID());
			if (enqTranlog.getBeneName() != null)
				p2pResp.setBeneName(enqTranlog.getBeneName());
			p2pResp.setRemitterMobNum(enqTranlog.getRemittorMobileNumber());
			p2pResp.setRemitterNmae(enqTranlog.getRemittorName());
			p2pResp.setRequestId(enqTranlog.getRequestId());
			p2pResp.setRrn(resp.txn.getCustRef());
			p2pResp.setTxnDate(DateUtils.apiresptxndate(enqTranlog.getTxnDate().toString()));
			p2pResp.setTxnId(resp.txn.getId());
			if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult().name())) {
				p2pResp.setResponseCode(ResultCode.APPROVED);
				result=reason(ResultCode.APPROVED);
				p2pResp.setResult(result);
				resp.impsReqTrace.responsecode=ResultCode.APPROVED;
			} else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult().name())) {
				if(errCode == null) errCode = resp.getResp().getErrCode();
				ImpsErrorCode channelRc = errorCodeService.findByNpciRc(errCode);
				p2pResp.setResponseCode(channelRc == null ? ResultCode.INVALID_TRANSACTION : channelRc.getChannelRc());
				result=reason(channelRc == null ? ResultCode.INVALID_TRANSACTION : channelRc.getChannelRc());
				p2pResp.setResult(result);
				resp.impsReqTrace.responsecode=channelRc == null ? ResultCode.INVALID_TRANSACTION : channelRc.getChannelRc();
			} else {
				p2pResp.setResponseCode(ResultCode.ISSUER_INOPERATIVE);
				result=reason(ResultCode.ISSUER_INOPERATIVE);
				p2pResp.setResult(result);
				resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
			}
			apiTraceLog.setStatus(p2pResp.result);
			apiTraceLog.setResponsecode(p2pResp.getResponseCode());
			apiTraceLog.setResponselogtime(new Date());
			apiTraceLogService.save(apiTraceLog);
			String uri = "http://" + apiTraceLog.getServeripport()+"/outwardMeta/P2PRespValAdd/txnId:" + resp.txn.id;
			resp.impsReqTrace.addNewEntry("SENDING RESPONSE TO CHANNEL");
			log.info("sending ValAdd response to channel url::{}", uri);
			channelConnector.postRequest(uri, p2pResp);
			resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			resp.impsReqTrace.log();
		} else if (!txnBefore5Mins) {
			log.info("{}::{} transaction is initiated before 5 minutes:{}", resp.impsReqTrace.apiName,resp.impsReqTrace.txnId, txnBefore5Mins);
		} else {
			log.info("{}::{} TranInfo Not found in NameEnqTranlog", resp.impsReqTrace.apiName,resp.impsReqTrace.txnId);
		}
	}
}


