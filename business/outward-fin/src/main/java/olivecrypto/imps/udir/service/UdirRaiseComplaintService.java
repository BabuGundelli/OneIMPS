
package olivecrypto.imps.udir.service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.CreateTranLogAutoService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.RaiseComplaintValidationService;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Slf4j
@Service
public class UdirRaiseComplaintService extends PublishResponseService {

	TranLogService tranLogService;
	String publicKey;
	boolean enable;
	PropertyService propertyService;
	ImpsProperties impsProperties;
	RaiseComplaintValidationService raiseComplaintValidationService;
	LogReqServerIpAndport reqServerIpAndport;
	PrepareAndSendRaiseComplaint prepareAndSendRaiseComplaint;
	CreateTranLogAutoService autoTranLogService;

	public UdirRaiseComplaintService(CreateTranLogAutoService autoTranLogService,TranLogService tranLogService, PrepareAndSendRaiseComplaint prepareAndSendRaiseComplaint,PropertyService propertyService,
			ImpsProperties impsProperties,@Nullable RaiseComplaintValidationService raiseComplaintValidationService,LogReqServerIpAndport reqServerIpAndport) {
		this.tranLogService = tranLogService;
		this.propertyService = propertyService;
		this.impsProperties = impsProperties;
		this.raiseComplaintValidationService = raiseComplaintValidationService;
		this.reqServerIpAndport=reqServerIpAndport;
		this.prepareAndSendRaiseComplaint=prepareAndSendRaiseComplaint;
		this.autoTranLogService=autoTranLogService;
	}
	
	@Async
	public void processUdirRaiseComplaintReq(RaiseComplaint req) {
		UdirResponse resp=new UdirResponse();
		try {
		   req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
		   reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(),req.reqTrace);
		   autoTranLogService.logUdirRaiseComplaintInTranLogAuto(req);
		   req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE,new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));		
			// Validation Service Call
			raiseComplaintValidationService.validateRequest(req);
			//validate regex RaiseComplaint
			raiseComplaintValidationService.validateReqlegRegxRaiseCompliant(req);
			TranLog tranlog = tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(req.request_id, req.remittor_mmid,req.remittor_mobile_number);
			if(tranlog==null) {
				log.info("{}::{} Tranlog not found ",req.txnid,req.reqTrace.apiName);
				req.reqTrace.addNewEntry("TRANLOG_NOT_FOUND");
				return;
			}
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			if (!tranlog.getTraninfo().endsWith("O")) {
				log.info("{}::DEBIT record not found in tranlog with orgtxnid::{} for txnid:{}",req.reqTrace.apiName, req.orgTxnId,req.txnid);
				resp.setCode("041");
				resp.setResult("COMPLAINT NOT ALLOWED");
				req.reqTrace.addNewEntry("DEBIT_RECORD_NOT_FOUND");
				publishUdirResponse(resp, req);
				return;
			}

			if ("Y".equals(tranlog.getComplaintRaised())) {
				log.info("{}::{} Complaint already raised for orgTxnId :{}",req.txnid,req.reqTrace.apiName,req.orgTxnId);			
				resp.setCode("042");
				resp.setResult("COMPLAINT ALREADY RAISED");
				req.reqTrace.addNewEntry("COMPLAINT_ALREADY_RAISED");
				publishUdirResponse(resp, req);
				return;
			}
			if (!validateRaiseComplaintPeriod(new Date(), tranlog.getTxndate(), req.orgTxnId,req.reqTrace)) {
				log.info("{}::{} Transaction date is more than 60 days for orgTxnId :{}",req.reqTrace.txnId,req.reqTrace.apiName,tranlog.getTxnid());
				resp.setCode("043");
				resp.setResult("TXN DATE IS MORE THAN 60 DAYS");
				req.reqTrace.addNewEntry("RAISE_COMPLAINT_PERIOD_EXPIRED");
				publishUdirResponse(resp, req);
				return;
			}
			if (tranlog != null && ResultCode.TIMEOUT.equals(tranlog.getResponsecode()) && tranlog.getReconResponseCode() == null
					|| tranlog.getReconResponseMessage() == null) {
				prepareAndSendRaiseComplaint.prepareReqComplaint(req, tranlog,req.txnid);
			} else {
				log.info("{} :: {} Transaction settled in Reconcilation process for rrn:{} for orgTxnId:{}",req.txnid,req.reqTrace.apiName, req.rrn, req.orgTxnId);
				resp.setCode("RC");
				resp.setResult("TRANSACTION ALREADY SETTLED");
				resp.setRequest_id(req.request_id);
				resp.setRrn(tranlog.getRrn());
				if (StringUtils.hasText(tranlog.getTxnid()))
					resp.setTxnid(tranlog.getTxnid());
				publishUdirResponse(resp, req);
				return;
			}
		} catch (IMPSException e) {
			log.warn("{}::{} Exception while validation RaiseComplaint for orgTxnId :{} with error :{}",req.txnid, req.reqTrace.apiName, req.orgTxnId,e.getDescription());
			resp.setCode(e.getCode());
			resp.setResult(e.getDescription());
			publishUdirResponse(resp, req);
			return;
		} catch (Exception e) {
			log.error("{}::{} Exception in ReqComplaint: ",req.txnid,req.reqTrace.apiName, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public boolean validateRaiseComplaintPeriod(Date todayDate, Date txndate, String orgTxnId,IMPSReqTrace trace) {
		long differenceInTime = todayDate.getTime() - txndate.getTime();
		long differenceInSeconds = TimeUnit.MILLISECONDS.toSeconds(differenceInTime) % 60;
		long differenceInMinutes = TimeUnit.MILLISECONDS.toMinutes(differenceInTime) % 60;
		long differenceInHours = TimeUnit.MILLISECONDS.toHours(differenceInTime) % 24;
		long differenceInDays = TimeUnit.MILLISECONDS.toDays(differenceInTime) % 365;
		long differenceInYears = TimeUnit.MILLISECONDS.toDays(differenceInTime) / 365l;
		log.info("{}::{} Original Txn done before : {} years, {} days, {} hours, {} minutes, {} seconds for OrgTxnId : {}",trace.txnId,trace.apiName,
				differenceInYears, differenceInDays, differenceInHours, differenceInMinutes, differenceInSeconds,
				orgTxnId);
		if (differenceInDays > 60) {
			log.info("{}::{} Txn date is more than 60 days. So, Can't allow to raise complaint for orgTxnid;{}",trace.txnId, trace.apiName,orgTxnId);
			return false;
		}
		return true;
	}
}
