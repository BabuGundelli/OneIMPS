package olivecrypto.imps.service;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.domain.ResultCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;

@Component
@Slf4j
public class PublishResponseService {

	@Autowired
	ChannelConnector channelConnector;
	@Autowired
	ResultCodeService resultCodeService;
	
	@Autowired
	TranLogService tranLogService;

	@Async
	public void publishP2AResponse(String rc, String message, P2AOutwardRequest req) {
		try {
			String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String result = reason(rc);
			updateFinalTranlog(rc, tranlog, result);
			if (req.reqTrace.apiName.equals("P2AFIRREQPAY")) {
				P2FirResponse response = new P2FirResponse();
				response.setRc(rc);
				response.setTxnId(req.txnid);
				result = "INVALID NBIN".equalsIgnoreCase(message) ? message : reason(rc);
				response.setResult(result);
				response.setRequestid(req.requestId);
				if (StringUtils.hasText(txnDate))
					response.setTxnDate(txnDate);
				if (StringUtils.hasText(rrn)) {
					response.setRrn(rrn);
				}
				channelConnector.sendFIRReqPayResponse(req, response);
				req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
				req.reqTrace.result = message;
				req.reqTrace.responsecode = rc;
				req.reqTrace.log();
				log.info("{}::{} P2Fir PAY Final Response :{} ", req.reqTrace.apiName, req.reqTrace.txnId,Log.toJson(response));
				return;
			}
			P2AResponse resp = new P2AResponse();
			resp.setRc(rc);
			resp.setTxnId(req.txnid);
			resp.setResult(result);
			resp.setRequestid(req.requestId);
			if (StringUtils.hasText(txnDate))
				resp.setTxnDate(txnDate);
			if (StringUtils.hasText(rrn))
				resp.setRrn(rrn);
			if (tranlog != null && tranlog.getBenename() != null && "00".equals(rc))
				resp.setBeneficiaryName(tranlog.getBenename());
			
			channelConnector.sendP2AReqPayResponse(req, resp);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.responsecode = rc;
			req.reqTrace.result = message;
			req.reqTrace.log();
			log.info("{}::{} P2A PAY Final Response :{}", req.reqTrace.apiName, req.reqTrace.txnId, Log.toJson(resp));
		} catch (Exception e) {
			log.error("{}::{} error while sending call back to the channel service details:{}", req.reqTrace.apiName,req.reqTrace.txnId, e);
		}
	}

	public void updateFinalTranlog(String rc, TranLog tranlog, String result) {
		if (tranlog != null) {
			if(!Arrays.asList("00", "000", "91", "R91", "A91").contains(rc)) {
				tranlog.setStatus(ReqTraceFields.FAILURE);
				tranlog.setFailureReason(result);
				tranlog.setFailurecode(rc);
			}
				
			tranlog.setResponsecode(rc);
			tranLogService.save(tranlog);
		}
	}
	
	public void publishUdirResponse(UdirResponse resp,RaiseComplaint req) {
		try {
			log.info("{}::{} RaiseComplaint Final Response :{} ", req.reqTrace.apiName, req.reqTrace.txnId,Log.toJson(resp));
			channelConnector.sendRaiseComplaintResponse(req, resp);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.responsecode=resp.getCode();
			req.reqTrace.result=resp.getResult();
			req.reqTrace.log();
		} catch (Exception e) {
			log.error("{}::{} error while sending call back to the channel service details:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
		}
	}
	
	public void publishUdirChkResponse(UdirResponse resp,ReqChkTxnStatus req) {
		try {
			log.info("{}::{} UdirReqChkStatus Final Response :{}", req.reqTrace.apiName, req.reqTrace.txnId,Log.toJson(resp));
			channelConnector.sendUdirChkStatusResponse(req, resp);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.responsecode=resp.getCode();
			req.reqTrace.result=resp.getResult();
			req.reqTrace.log();
		} catch (Exception e) {
			log.error("{}::{} error while sending call back to the channel service details:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
		}
	}

	public void publishP2PResponse(String rc, String message, P2POutwardRequest req) {
		try {
			String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			TranLog tranlog=(TranLog)req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			String result=reason(rc);
			updateFinalTranlog(rc, tranlog, result);
			P2PResponse response = new P2PResponse();
			response.setTxnId(req.txnid);
			response.setResponseCode(rc);
			response.setResult(result);
			response.setRequestId(req.requestId);
			if (StringUtils.hasText(txnDate))
				response.setTxnDate(txnDate);
			if (StringUtils.hasText(rrn))
				response.setRrn(rrn);
			if (tranlog != null && tranlog.getBenename() != null && "00".equals(rc)) 
				response.setBeneName(tranlog.getBenename());
			
			channelConnector.sendP2PReqPayResponse(req, response);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.result=message;
			req.reqTrace.responsecode=rc;
			req.reqTrace.log();
			log.info("{}::{} P2P PAY Final Response :{} ", req.reqTrace.apiName, req.reqTrace.txnId,Log.toJson(response));
		} catch (Exception e) {
			log.error("{}::{} error while sending call back to the channel service details:{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
		}

	}
	
	public void publishCheckResponse(String rc, IMPSReqTrace trace) {
		try {
			if ("P2PREQCHKTXN".equals(trace.apiName)) {
				P2PCheckStatus req = (P2PCheckStatus) trace.contextMap.get("P2PREQCHKTXN");
				String txnDate = (String) trace.contextMap.get(ReqTraceFields.TXNDATE);
				String rrn = (String) trace.contextMap.get(ReqTraceFields.RRN);
				String beneName = (String) trace.contextMap.get(ReqTraceFields.BENENAME);
				P2PResponse re = new P2PResponse();
				re.setResponseCode(rc);
				String desc = chkreason(rc);
				re.setResult(desc);
				re.setTxnId(req.txnid);
				re.setRequestId(req.requestid);
				if (StringUtils.hasText(txnDate))
					re.setTxnDate(txnDate);
				if (StringUtils.hasText(rrn))
					re.setRrn(rrn);
				if (StringUtils.hasText(beneName)) {
					re.setBeneName(beneName);
				}
				channelConnector.sendP2PChkTxnResponse(req, re);
				req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
				req.reqTrace.responsecode = rc;
				req.reqTrace.result=desc;
				log.info("{}::{} P2PCHK Final Response :{}", req.reqTrace.apiName, req.reqTrace.txnId,Log.toJson(re));
				req.reqTrace.log();
			} else if("P2AREQCHKTXN".equals(trace.apiName)) {
				P2ACheckStatus req = (P2ACheckStatus) trace.contextMap.get("P2AREQCHKTXN");
				P2AResponse re = new P2AResponse();
				String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
				String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
				String beneName = (String) req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
				re.setRc(rc);
				String desc = chkreason(rc);
				re.setTxnId(req.txnid);
				re.setResult(desc);
				re.setRrn(rrn);
				re.setRequestid(req.requestid);
				if (StringUtils.hasText(txnDate))
					re.setTxnDate(txnDate);
				if (StringUtils.hasText(rrn))
					re.setRrn(rrn);
				if (StringUtils.hasText(beneName)) {
					re.setBeneficiaryName(beneName);
				}
				channelConnector.sendP2AChkTxnResponse(req, re);
				req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
				req.reqTrace.result=desc;
				req.reqTrace.responsecode = rc;
				log.info("{}::{} P2ACHK Final Response :{}", req.reqTrace.apiName, req.reqTrace.txnId,Log.toJson(re));
				req.reqTrace.log();
			}	
		} catch (Exception e) {
			log.error("{}::{} error while sending ChkStatus call back to the channel service details:{}", trace.apiName, trace.txnId, e);
		}
	}

	protected String reason(String rc) {
	    try {
	    	ResultCode resultCode = resultCodeService.findResultCode(rc);
			String reason = (resultCode != null && resultCode.getDescription() != null) ? resultCode.getDescription()
					: (olivecrypto.imps.util.ResultCode.APPROVED.equals(rc) ? ReqTraceFields.SUCCESS
							: ReqTraceFields.SYSTEM_MALFUNCTION);
			return reason;
		} catch (Exception e) {
			log.error("error while fetching transaction status :{}", e);
		}
	    return null;
	  }
	
	protected String chkreason(String rc) {
	    try {
	    	ResultCode resultCode = resultCodeService.findResultCode(rc);
			String reason = (resultCode != null && resultCode.getDescription() != null) ? resultCode.getDescription()
					: (olivecrypto.imps.util.ResultCode.APPROVED.equals(rc) ? ReqTraceFields.SUCCESS
							: "PROCESSOR DOWN");
			return reason;
		} catch (Exception e) {
			log.error("error while checking txn reason details:{}", e);
		}
	    return null;
	  }
	public void publishP2AErrorMspResponse(P2AOutwardRequest req, String errorCode, String reason, String requestId) {
		P2AResponse p2Aresp = new P2AResponse();
		p2Aresp.setRc(errorCode);
		p2Aresp.setResult(reason);
		p2Aresp.setRequestid(requestId != null ? requestId : "");
		p2Aresp.setTxnId(req.txnid);
		p2Aresp.setAck("Error");
		channelConnector.sendP2AReqPayResponse(req, p2Aresp);
	}
	public void returnP2AErrorMspResponse(P2AOutwardRequest req, String errorCode, String reason, String requestId, DeferredResult<P2AResponse> dr) {
		P2AResponse p2Aresp = new P2AResponse();
		p2Aresp.setRc(errorCode);
		p2Aresp.setResult(reason);
		p2Aresp.setRequestid(requestId != null ? requestId : "");
		p2Aresp.setTxnId(req.txnid);
		p2Aresp.setAck("Error");
		dr.setResult(p2Aresp);
	}
	
	public void postPositiveAck( DeferredResult<P2AResponse> dr, P2AOutwardRequest req,TranLog tranLog) {
		String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
		P2AResponse p2Aresp = new P2AResponse();
		p2Aresp.setTxnId(req.txnid);
		p2Aresp.setAck("Y");
		p2Aresp.setTxnDate(txnDate);
		p2Aresp.setRrn(rrn);
		p2Aresp.setRequestid(req.requestId);
		dr.setResult(p2Aresp);
	}
	
	public void postPositiveAckFir( DeferredResult<P2FirResponse> dr, P2AOutwardRequest req,TranLog tranLog) {
		String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
		P2FirResponse p2Aresp = new P2FirResponse();
		p2Aresp.setTxnId(req.txnid);
		p2Aresp.setAck("Y");
		p2Aresp.setTxnDate(txnDate);
		p2Aresp.setRrn(rrn);
		p2Aresp.setRequestid(req.requestId);
		dr.setResult(p2Aresp);
	}
	
	public void postPositiveAck( DeferredResult<P2PResponse> dr, P2POutwardRequest req,TranLog tranLog) {
		String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
		P2PResponse p2pResp = new P2PResponse();
		p2pResp.setTxnId(req.txnid);
		p2pResp.setAck("Y");
		p2pResp.setTxnDate(txnDate);
		p2pResp.setRrn(rrn);
		p2pResp.setRequestId(req.requestId);
		dr.setResult(p2pResp);
	}
	
	public void postPositiveAck( DeferredResult<P2PResponse> dr, P2PCheckStatus req,TranLog tranLog) {
		String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		P2PResponse p2pResp = new P2PResponse();
		p2pResp.setTxnId(req.txnid);
		p2pResp.setAck("Y");
		p2pResp.setTxnDate(txnDate);
		p2pResp.setRrn(tranLog.getRrn());
		p2pResp.setRequestId(req.requestid);
		p2pResp.setResult(chkreason("91"));
		p2pResp.setBeneName(tranLog.getBenename());
		dr.setResult(p2pResp);
	}
	
	public void postPositiveAck( DeferredResult<P2AResponse> dr, P2ACheckStatus req,TranLog tranLog) {
		String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		P2AResponse p2Aresp = new P2AResponse();
		p2Aresp.setTxnId(req.txnid);
		p2Aresp.setAck("Y");
		p2Aresp.setTxnDate(txnDate);
		p2Aresp.setRrn(tranLog.getRrn());
		p2Aresp.setResult(chkreason("91"));
		p2Aresp.setRc("91");
		p2Aresp.setBeneficiaryName(tranLog.getBenename());
		p2Aresp.setRequestid(req.requestid);
		dr.setResult(p2Aresp);
	}
	
	public void publishP2AFirErrorMspResponse(P2AOutwardRequest req, String errorCode, String reason, String requestId) {
		P2FirResponse p2AFirresp = new P2FirResponse();
		p2AFirresp.setRc(errorCode);
		p2AFirresp.setResult(reason);
		p2AFirresp.setTxnId(req.txnid);
		p2AFirresp.setRequestid(requestId != null ? requestId : "");
		channelConnector.sendFIRReqPayResponse(req, p2AFirresp);
	}
	
	public void publishP2PErrorMspResponse(P2POutwardRequest req, String errorCode, String reason, String requestId) {
		P2PResponse p2Presp = new P2PResponse();
		p2Presp.setResponseCode(errorCode);
		p2Presp.setResult(reason);
		p2Presp.setTxnId(req.txnid);
		p2Presp.setRequestId(requestId != null ? requestId : "");
		channelConnector.sendP2PReqPayResponse(req, p2Presp);
	}
	
	public void publishP2AcheckErrorMsp(P2ACheckStatus req, String errorCode, String reason, String requestId) {
		P2AResponse p2a = new P2AResponse();
		p2a.setTxnId(req.txnid);
		p2a.setRequestid(requestId != null ? requestId : "");
		p2a.setRc(errorCode);
		p2a.setResult(chkreason(errorCode));
		channelConnector.sendP2AChkTxnResponse(req, p2a);;
	}
	
	public void publishP2PcheckErrorMsp(P2PCheckStatus req, String errorCode, String reason, String requestId) {
		P2PResponse p2p = new P2PResponse();
		p2p.setTxnId(req.txnid);
		p2p.setRequestId(requestId != null ? requestId : "");
		p2p.setResponseCode(errorCode);
		p2p.setResult(chkreason(errorCode));
		channelConnector.sendP2PChkTxnResponse(req, p2p);;
	}
}
