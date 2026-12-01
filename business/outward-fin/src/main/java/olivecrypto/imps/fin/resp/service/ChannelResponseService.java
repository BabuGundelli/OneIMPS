package olivecrypto.imps.fin.resp.service;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.APITraceLogService;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.TranLogAutoService;
import olivecrypto.imps.data.RespChkTxnData;
import olivecrypto.imps.data.RespPayData;
import olivecrypto.imps.domain.APITraceLog;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.ChannelConnector;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.SMSSenderService;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.DateUtils;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.UdirUtil;
/*
 * this class is used to send the callbacks to channel service
 */
@Service
@Slf4j
public class ChannelResponseService extends PublishResponseService{
	
	ImpsErrorCodeService errorCodeService;
	APITraceLogService apiTraceLogService;
	ChannelConnector channelConnector;
	SMSSenderService smsSenderService;
    TranLogAutoService tranlogAutoService;
    @Value("${channel.protocal:http://}")
	String channelprotocal;

	public ChannelResponseService(SMSSenderService smsSenderService,ImpsErrorCodeService errorCodeService, APITraceLogService apiTraceLogService,
			ChannelConnector channelConnector,TranLogAutoService tranlogAutoService) {
		this.errorCodeService = errorCodeService;
		this.apiTraceLogService = apiTraceLogService;
		this.channelConnector = channelConnector;
		this.smsSenderService=smsSenderService;
		this.tranlogAutoService=tranlogAutoService;
	}
	public void publishPaymentResponse(APITraceLog apiTraceLog,TranLog tranlog,RespPayData resp) {	
		if (apiTraceLog == null) {
			log.info("{}::{} APITraceLog Not found in Tranlog", resp.impsReqTrace.apiName, resp.impsReqTrace.txnId);
			resp.impsReqTrace.addNewEntry("API_TRACELOG_NOT_FOUND");
			resp.impsReqTrace.log();
			return;
		}
		String tranInfo = tranlog.getTraninfo();
		String initiationMode = resp.getRespPay().getTxn().getInitiationMode();
		if ("12".equalsIgnoreCase(initiationMode)) {
		    prepareFirResponseForChannel(apiTraceLog, tranlog, resp);
		    return;
		}
		switch (tranInfo != null ? tranInfo: "") {
		case "P2PO":
			prepareP2PResponseForChannel(apiTraceLog, tranlog, resp);
			break;
		case "P2AO":
			PrepareP2AResponseForChannel(apiTraceLog, tranlog, resp);
			break;
		default:
			log.info("{}::{} Unsupported TranInfo or mode", resp.impsReqTrace.apiName, resp.impsReqTrace.txnId);
		}
	}
	
	public void publishChkResponse(APITraceLog apiTraceLog,TranLog tranlog,RespChkTxnData resp) {	
		if (apiTraceLog == null) {
			log.info("{}::{} APITraceLog Not found in Tranlog", resp.impsReqTrace.apiName, resp.impsReqTrace.txnId);
			resp.impsReqTrace.addNewEntry("API_TRACELOG_NOT_FOUND");
			resp.impsReqTrace.log();
			return;
		}	
		String tranInfo = tranlog.getTraninfo();
		switch (tranInfo != null ? tranInfo: "") {
		case "P2AO":
			PrepareP2AChkResponseForChannel(apiTraceLog, tranlog, resp);
			break;
		case "P2PO":
			PrepareP2PChkResponseForChannel(apiTraceLog, tranlog, resp);
			break;
		default:
			log.info("{}::{} Unsupported TranInfo or mode", resp.impsReqTrace.apiName, resp.impsReqTrace.txnId);
		}

	}
	public void prepareFirResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespPayData resp) {
		resp.impsReqTrace.addNewEntry("PREPARING_RESPONSE");
		String errCode;
		String result;
		P2FirResponse firResp=new P2FirResponse();
		firResp.setBeneficiaryActype(tranlog.getBeneficiaryacctype());
		firResp.setRemitteraccno(tranlog.getRemittoraccountnumber());
		firResp.setRemitterIfsc(tranlog.getRemmiterifsc());
		firResp.setRemitterName(tranlog.getRemittorname());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult()) && tranlog.getBenename()!=null)
			firResp.setBeneficiaryName(tranlog.getBenename());
		
		firResp.setRequestid(tranlog.getRequestid());
		firResp.setRrn(resp.txn.getCustRef());
		firResp.setTxnDate(DateUtils.apiresptxndate(tranlog.getTxndate().toString()));
		firResp.setTxnId(resp.txn.getId());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult())) {
			firResp.setRc(ResultCode.APPROVED);
			result=reason(ResultCode.APPROVED);
			firResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.APPROVED;
		} else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult())) {
			errCode =(String)resp.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			firResp.setRc(errCode);
			result=reason(errCode);
			firResp.setResult(result);
			resp.impsReqTrace.responsecode=errCode;
		} else {
			firResp.setRc(ResultCode.ISSUER_INOPERATIVE);
			result=reason(ResultCode.ISSUER_INOPERATIVE);
			firResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
		}
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(firResp.getRc());
		apiTraceLog.setResponselogtime(new Date());
		String uri = channelprotocal + apiTraceLog.getServeripport()+"/fin/P2AFirRespPay/txnId:" + resp.txn.id;
		resp.impsReqTrace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending FIR RespPay response to channel url::{}", uri);
		apiTraceLogService.save(apiTraceLog);
		resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		channelConnector.postRequest(uri, firResp);
		resp.impsReqTrace.responsecode=firResp.getRc();
		resp.impsReqTrace.log();
	}
	public void prepareP2PResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespPayData resp) {
		resp.impsReqTrace.addNewEntry("PREPARING_RESPONSE");
		String errCode;
		String result;
		P2PResponse p2pResp = new P2PResponse();
		p2pResp.setBeneMmid(tranlog.getBenemmid());
		p2pResp.setRemitterMmid(tranlog.getRemittormmid());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult()) && tranlog.getBenename()!=null)
			p2pResp.setBeneName(tranlog.getBenename());
		
		p2pResp.setRemitterMobNum(tranlog.getRemittorMobileNumber());
		p2pResp.setRemitterNmae(tranlog.getRemittorname());
		p2pResp.setRequestId(tranlog.getRequestid());
		p2pResp.setRrn(resp.txn.getCustRef());
		p2pResp.setTxnDate(DateUtils.apiresptxndate(tranlog.getTxndate().toString()));
		p2pResp.setTxnId(resp.txn.getId());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult())) {
			p2pResp.setResponseCode(ResultCode.APPROVED);
			result=reason(ResultCode.APPROVED);
			p2pResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.APPROVED;
		} else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult())) {
			errCode =(String)resp.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			p2pResp.setResponseCode(errCode);
			result=reason(errCode);
			p2pResp.setResult(result);
			resp.impsReqTrace.responsecode=errCode;
		} else {
			p2pResp.setResponseCode(ResultCode.ISSUER_INOPERATIVE);
			result=reason(ResultCode.ISSUER_INOPERATIVE);
			p2pResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
		}
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(p2pResp.getResponseCode());
		apiTraceLog.setResponselogtime(new Date());
		apiTraceLogService.save(apiTraceLog);
		String uri = channelprotocal + apiTraceLog.getServeripport()+"/fin/P2PRespPay/txnId:" + resp.txn.id;
		resp.impsReqTrace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending P2P RespPay response to channel url::{}", uri);
		channelConnector.postRequest(uri, p2pResp);
		resp.impsReqTrace.responsecode=p2pResp.getResponseCode();
		resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		resp.impsReqTrace.log();
	}
	public void PrepareP2AResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespPayData resp) {
		resp.impsReqTrace.addNewEntry("PREPARING_RESPONSE");
		String errCode;
		String result;
		P2AResponse p2aResp = new P2AResponse();
		p2aResp.setBeneficiaryActype(tranlog.getBeneficiaryacctype());
		p2aResp.setRemitteraccno(tranlog.getRemittoraccountnumber());
		p2aResp.setRemitterIfsc(tranlog.getRemmiterifsc());
		p2aResp.setRemitterName(tranlog.getRemittorname());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult()) && tranlog.getBenename() != null)
			p2aResp.setBeneficiaryName(tranlog.getBenename());
		
		p2aResp.setRequestid(tranlog.getRequestid());
		p2aResp.setRrn(resp.txn.getCustRef());
		p2aResp.setTxnDate(DateUtils.apiresptxndate(tranlog.getTxndate().toString()));
		p2aResp.setTxnId(resp.txn.getId());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult())) {
			p2aResp.setRc(ResultCode.APPROVED);
			result=reason(ResultCode.APPROVED);
			p2aResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.APPROVED;
		} else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult())) {
			errCode =(String)resp.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			p2aResp.setRc(errCode);
			result=reason(errCode);
			p2aResp.setResult(result);
			resp.impsReqTrace.responsecode=errCode;
		} else {
			p2aResp.setRc(ResultCode.ISSUER_INOPERATIVE);
			result=reason(ResultCode.ISSUER_INOPERATIVE);
			p2aResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
		}
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(p2aResp.getRc());
		apiTraceLog.setResponselogtime(new Date());
		String uri =channelprotocal + apiTraceLog.getServeripport()+"/fin/P2ARespPay/txnId:" + resp.txn.id;
		resp.impsReqTrace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending P2A RespPay response to channel url::{}", uri);
		apiTraceLogService.save(apiTraceLog);
		channelConnector.postRequest(uri, p2aResp);
		resp.impsReqTrace.responsecode=p2aResp.getRc();
		resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		resp.impsReqTrace.log();
	}
	public void PrepareP2AChkResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespChkTxnData resp) {
		resp.impsReqTrace.addNewEntry("PREPARING_RESPONSE");
		String result;
		P2AResponse p2aResp = new P2AResponse();
		p2aResp.setRequestid(tranlog.getRequestid());
		p2aResp.setBeneficiaryActype(tranlog.getBeneficiaryacctype());
		p2aResp.setRemitteraccno(tranlog.getRemittoraccountnumber());
		p2aResp.setRemitterIfsc(tranlog.getRemmiterifsc());
		p2aResp.setRemitterName(tranlog.getRemittorname());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult()) && tranlog.getBenename()!=null)
			p2aResp.setBeneficiaryName(tranlog.getBenename());
		
		p2aResp.setRequestid(tranlog.getRequestid());
		p2aResp.setRrn(resp.txn.getCustRef());
		p2aResp.setTxnDate(DateUtils.apiresptxndate(tranlog.getTxndate().toString()));
		p2aResp.setTxnId(resp.txn.getId());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult())) {
			p2aResp.setRc(ResultCode.APPROVED);
			result=chkreason(ResultCode.APPROVED);
			p2aResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.APPROVED;
		} else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult())) {
			String rc=(String)resp.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			if (!ResultCode.ORIGINALTXN_FAILED.equals(rc))
				rc = ResultCode.TIMEOUT;
			p2aResp.setRc(rc);
			result=chkreason(rc);
			p2aResp.setResult(result);
			resp.impsReqTrace.responsecode= rc;
		} else {
			p2aResp.setRc(ResultCode.ISSUER_INOPERATIVE);
			result=chkreason(ResultCode.ISSUER_INOPERATIVE);
			p2aResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
		}
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(p2aResp.getRc());
		apiTraceLog.setResponselogtime(new Date());
		String uri = channelprotocal + apiTraceLog.getServeripport()+"/fin/P2ARespChkStatus/txnId:" + resp.txn.id;
		resp.impsReqTrace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending P2ARespChkStatus response to channel url::{}", uri);
		apiTraceLogService.save(apiTraceLog);
		channelConnector.postRequest(uri, p2aResp);
		resp.impsReqTrace.responsecode=p2aResp.getRc();
		resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		resp.impsReqTrace.log();
	}
	
	public void PrepareP2PChkResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespChkTxnData resp) {
		resp.impsReqTrace.addNewEntry("PREPARING_RESPONSE");
		String result;
		P2PResponse p2pResp = new P2PResponse();
		p2pResp.setBeneMmid(tranlog.getBenemmid());
		p2pResp.setRemitterMmid(tranlog.getRemittormmid());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult()) && tranlog.getBenename()!=null)
			p2pResp.setBeneName(tranlog.getBenename());
		
		p2pResp.setRemitterMobNum(tranlog.getRemittorMobileNumber());
		p2pResp.setRemitterNmae(tranlog.getRemittorname());
		p2pResp.setRequestId(tranlog.getRequestid());
		p2pResp.setRrn(resp.txn.getCustRef());
		p2pResp.setTxnDate(DateUtils.apiresptxndate(tranlog.getTxndate().toString()));
		p2pResp.setTxnId(resp.txn.getId());
		if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult())) {
			p2pResp.setResponseCode(ResultCode.APPROVED);
			result=chkreason(ResultCode.APPROVED);
			p2pResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.APPROVED;
		} 
		else if (ReqTraceFields.FAILURE.equalsIgnoreCase(resp.getResp().getResult())) {
			String rc=(String)resp.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			if (!ResultCode.ORIGINALTXN_FAILED.equals(rc))
				rc = ResultCode.TIMEOUT;
			p2pResp.setResponseCode(rc);
			result = chkreason(rc);
			p2pResp.setResult(result);
			resp.impsReqTrace.responsecode = rc;
		}
		else {
			p2pResp.setResponseCode(ResultCode.ISSUER_INOPERATIVE);
			result=chkreason(ResultCode.ISSUER_INOPERATIVE);
			p2pResp.setResult(result);
			resp.impsReqTrace.responsecode=ResultCode.ISSUER_INOPERATIVE;
		}
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(p2pResp.getResponseCode());
		apiTraceLog.setResponselogtime(new Date());
		apiTraceLogService.save(apiTraceLog);
		String uri = channelprotocal + apiTraceLog.getServeripport()+"/fin/P2PRespChkStatus/txnId:" + resp.txn.id;
		resp.impsReqTrace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending P2PRespChkStatus response to channel url::{}", uri);
		channelConnector.postRequest(uri, p2pResp);
		resp.impsReqTrace.responsecode=p2pResp.getResponseCode();
		resp.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		resp.impsReqTrace.log();
	}
	
	public void publishUdirComplaintResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespComplaint resp,
			IMPSReqTrace trace) {
		trace.addNewEntry("PREPARING_RESPONSE");
		if (apiTraceLog == null || resp==null) {
			log.info("{}::{} ApiTraceLog or Resp not found", trace.apiName, trace.txnId);
			trace.addNewEntry("API_TRACELOG_NOT_FOUND");
			trace.log();
			return;
		}
		TranLogAuto tranLogAuto = tranlogAutoService.findByOrgRrnAndTxnid(resp.getTxn().getOrgRrn(),resp.getTxn().getId());
		if (tranLogAuto == null) {
			log.info("{}::{} TranLogAuto not Found", trace.apiName, trace.txnId);
		}
		
		UdirResponse udirResp = new UdirResponse();
		String txnDate = DateUtil.getDate(resp.getTxn().getTs()).toString();
		RespComplaint.Resp.Ref refAdj = UdirUtil.getRef(resp.getResp(), olivecrypto.imps.udir.RefType.ADJ);
        udirResp.setCode(resp.getResp().getTxnRespCode());
        udirResp.setResult(resp.getResp().getResult());
		udirResp.setRequest_id(tranlog.getRequestid());
		udirResp.setRespadjamount(String.valueOf(tranlog.getAmount()));
		udirResp.setCrn(resp.getResp().getCrn());
		udirResp.setRrn(resp.getTxn().getOrgRrn());
		udirResp.setTxnid(tranlog.getTxnid());
		udirResp.setTxndate(txnDate);

		if (resp.getResp().getRefDisp() != null && !resp.getResp().getRefDisp().isEmpty()) {
			udirResp.setRespadjcode(resp.getResp().getRefDisp().get(0).getAdjCode());
			udirResp.setRespadjflag(resp.getResp().getRefDisp().get(0).getAdjFlag());
		} else if (refAdj != null) {
			udirResp.setRespadjcode(refAdj.getAdjCode());
			udirResp.setRespadjflag(refAdj.getAdjFlag());
			udirResp.setAdjremarks(refAdj.getAdjRemarks());
		} else if (tranLogAuto != null) {
			udirResp.setRespadjflag(tranLogAuto.getAdjFlag());
			udirResp.setRespadjcode(tranLogAuto.getAdjCode());
			udirResp.setAdjremarks(tranLogAuto.getAdjDesc());
		}
		String rc=resp.getResp().getTxnRespCode();
		trace.responsecode = rc;
		log.info("{}::{} final UDIR Complaint Response:{}", resp.getTxn().getId(), trace.apiName,GsonUtil.getGson().toJson(udirResp));
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(rc);
		apiTraceLog.setResponselogtime(new Date());
		apiTraceLogService.save(apiTraceLog);
		String uri =channelprotocal + apiTraceLog.getServeripport() + "/udir/RespComplaint/txnId:" + resp.getTxn().getId();
		trace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending RespComplaint response to channel url::{}", uri);
		channelConnector.postRequest(uri, udirResp);
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}

	
	public void PublishUdirChkResponseForChannel(APITraceLog apiTraceLog, TranLog tranlog, RespChkTxn resp,IMPSReqTrace trace,String txnid) {
		trace.addNewEntry("PREPARING_RESPONSE");
		String rc;
		if (apiTraceLog == null) {
			log.info("{}::{} apiTraceLog is null, cannot send response to channel", trace.apiName, trace.txnId);
			return;
		}	
		UdirResponse udirResp = new UdirResponse();
		//we need to give the original transaction txnid to channel service in response object
		if (resp != null) {
			if ("00".equalsIgnoreCase(resp.getResp().getTxnRespCode())|| "08".equalsIgnoreCase(resp.getResp().getTxnRespCode())) {
				if (resp.getResp().getRefDisp() != null && !resp.getResp().getRefDisp().isEmpty()) {
					RespChkTxn.Resp.RefDisp refDisp = resp.getResp().getRefDisp().get(0);
					udirResp.setRequest_id(tranlog.getRequestid());
					udirResp.setRrn(tranlog.getRrn());
					udirResp.setCode(resp.getResp().getTxnRespCode());
					udirResp.setResult(resp.getResp().getResult());
					udirResp.setRespadjcode(refDisp.getAdjCode());
					udirResp.setRespadjflag(refDisp.getAdjFlag());
					udirResp.setRespadjamount(refDisp.getAdjAmt());
					if (refDisp.getAdjRemarks() != null)
						udirResp.setAdjremarks(resp.getResp().getRefDisp().get(0).getAdjRemarks());
					if (StringUtils.hasText(tranlog.getTxnid())) 
						udirResp.setTxnid(tranlog.getTxnid());
				} else {
					log.info("{}::{} RefDesp is null ",trace.apiName, trace.txnId);
					udirResp.setRequest_id(tranlog.getRequestid());
					udirResp.setRrn(tranlog.getRrn());
					udirResp.setCode(resp.getResp().getTxnRespCode());
					udirResp.setResult(resp.getResp().getResult());
					if (StringUtils.hasText(tranlog.getTxnid()))
						udirResp.setTxnid(tranlog.getTxnid());				}
			} else {
				log.info("{}::{} Transaction demeed approved from beneficiary",trace.apiName, trace.txnId);
				if (resp.getResp().getRefDisp() != null && !resp.getResp().getRefDisp().isEmpty()) {
					RespChkTxn.Resp.RefDisp refDisp = resp.getResp().getRefDisp().get(0);
					tranlog.setReconResponseCode(resp.getResp().getRefDisp().get(0).getAdjCode());
					tranlog.setReconResponseMessage(resp.getResp().getRefDisp().get(0).getAdjFlag());
					udirResp.setResult(resp.getResp().getResult());
					udirResp.setCode(resp.getResp().getTxnRespCode());
					 if (resp.getResp().getCrn() != null)
						 udirResp.setCrn(resp.getResp().getCrn());
					udirResp.setRrn(tranlog.getRrn());
					udirResp.setRespadjcode(refDisp.getAdjCode());
					udirResp.setRespadjflag(refDisp.getAdjFlag());
					udirResp.setRespadjamount(refDisp.getAdjAmt());
					if (resp.getResp().getRef() != null && !resp.getResp().getRef().isEmpty()) {
						if (resp.getResp().getRef().size() >= 1
								&& resp.getResp().getRef().get(1).getType().equalsIgnoreCase("ADJ")
								&& resp.getResp().getRef().get(1).getAdjRemarks() != null)
							udirResp.setAdjremarks(resp.getResp().getRef().get(1).getAdjRemarks());
					}
					if (StringUtils.hasText(tranlog.getTxnid()))
						udirResp.setTxnid(tranlog.getTxnid());
				}
			}
			rc=resp.getResp().getTxnRespCode();
		}else {
			log.info("{}::{} UDIR RespChkTxn is null/empty ",trace.apiName, trace.txnId);
			udirResp.setTxnid(trace.txnId);
			udirResp.setCode(ResultCode.TIMEOUT);
			udirResp.setResult(ReqTraceFields.TIMEOUT);
			udirResp.setRequest_id(tranlog.getRequestid());
			udirResp.setRrn(tranlog.getRrn());
			rc=ResultCode.TIMEOUT;
		}	
		log.info("{}::{} final UDIR RespChkTxn Response:{}",resp.getTxn().getId(),trace.apiName, GsonUtil.getGson().toJson(udirResp));
		apiTraceLog.setStatus(ReqTraceFields.SUCCESS);
		apiTraceLog.setResponsecode(rc);
		apiTraceLog.setResponselogtime(new Date());
		String uri = channelprotocal + apiTraceLog.getServeripport()+"/udir/RespChkTxn/txnId:" + txnid;
		apiTraceLogService.save(apiTraceLog);
		trace.responsecode=rc;
		trace.addNewEntry("SENDING_TO_CHANNEL");
		log.info("sending UDIR RespChkTxn response to channel url::{}", uri);
		channelConnector.postRequest(uri, udirResp);
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}
	
}
