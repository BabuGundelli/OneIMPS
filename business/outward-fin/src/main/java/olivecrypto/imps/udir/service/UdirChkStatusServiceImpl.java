package olivecrypto.imps.udir.service;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.UdirComplaintTranlogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.UdirComplaintTranlog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.service.CreateTranLogAutoService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.service.UdirChkStatusService;
import olivecrypto.imps.service.UdirChkStatusValidationService;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class UdirChkStatusServiceImpl extends PublishResponseService implements UdirChkStatusService {

	TranLogService tranLogService;
	PropertyService propertyService;
	ImpsProperties impsProperties;
	LogReqServerIpAndport reqServerIpAndport;
	UdirChkStatusValidationService udirChkStatusValidationService;
	UdirComplaintTranlogService udirComplaintTranlogService;
	PrepareAndSendUdirReqChkTxn prepareAndSendUdirReqChkTxn;
	CreateTranLogAutoService autoTranLogAutoService;
	
	public UdirChkStatusServiceImpl(TranLogService tranLogService,CreateTranLogAutoService autoTranLogAutoService,
			PrepareAndSendUdirReqChkTxn prepareAndSendUdirReqChkTxn,
			@Nullable UdirComplaintTranlogService udirComplaintTranlogService, PropertyService propertyService,
			ImpsProperties impsProperties,@Nullable UdirChkStatusValidationService udirChkStatusValidationService,
			LogReqServerIpAndport reqServerIpAndport) {
		this.tranLogService = tranLogService;
		this.propertyService = propertyService;
		this.impsProperties = impsProperties;
		this.reqServerIpAndport = reqServerIpAndport;
		this.udirChkStatusValidationService = udirChkStatusValidationService;
		this.udirComplaintTranlogService = udirComplaintTranlogService;
		this.prepareAndSendUdirReqChkTxn = prepareAndSendUdirReqChkTxn;
		this.autoTranLogAutoService=autoTranLogAutoService;
	}

	@Async
	@Override
	public void processUdirReqChkTxnReq(ReqChkTxnStatus req) {
		UdirResponse resp=new UdirResponse();
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(),req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE,new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			udirChkStatusValidationService.validateReqChk(req);
			udirChkStatusValidationService.validateReqlegRegxCheckStatus(req);
			TranLog tranlog = tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(req.request_id, req.remittor_mmid,
					req.remittor_mobile_number);
			if(tranlog==null) {
				log.info("{}::{} Tranlog not found for requestId:{} ",req.txnid,req.reqTrace.apiName,req.request_id);
				req.reqTrace.addNewEntry("TRANLOG_NOT_FOUND");
				resp.setCode("RMO");
				resp.setResult("ORIGINAL REQUEST NOT FOUND");
				publishUdirChkResponse(resp, req);
				return;
			}
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranlog);
			autoTranLogAutoService.logUdirReqChkTxnInTranLogAuto(req,tranlog);
			tranlogValidation(req, tranlog,resp);
		} catch (IMPSException e) {
			log.warn("{}::{} Exception while validation ReqChkStatus error:{}",req.txnid, req.reqTrace.apiName,e.getDescription());
			resp.setCode(e.getCode());
			resp.setResult(e.getDescription());
			publishUdirChkResponse(resp, req);
		} catch (Exception e) {
			log.error("{}::{} Exception in processing ReqChkStatus error : ", req.txnid, req.reqTrace.apiName, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	
	private void tranlogValidation(ReqChkTxnStatus reqchk, TranLog tranlog,UdirResponse resp) {
		try {
			if (!tranlog.getTraninfo().endsWith("O")) {
				log.info("{}::{} DEBIT record not found in tranlog for orgTxnid:{}", reqchk.txnid,reqchk.reqTrace.apiName,tranlog.getTxnid());
				reqchk.reqTrace.addNewEntry("DEBIT_RECORD_NOT_FOUND");
				resp.setCode("041");
				resp.setResult("CHECK STATUS NOT ALLOWED");
				publishUdirChkResponse(resp, reqchk);
				return;
			}
			if (StringUtils.hasText(tranlog.getResponsecode()) && !ResultCode.TIMEOUT.equalsIgnoreCase(tranlog.getResponsecode())) {
				log.info("{}::{} Tranlog rc null/not equal to 91 rc :{} for orgTxnid:{}", reqchk.txnid,reqchk.reqTrace.apiName,tranlog.getResponsecode(),tranlog.getTxnid());
				resp.setCode(tranlog.getResponsecode());
				resp.setResult(tranlog.getStatus());
				resp.setRequest_id(reqchk.request_id);
				resp.setRrn(reqchk.rrn);
				if (StringUtils.hasText(tranlog.getTxnid()))
					resp.setTxnid(tranlog.getTxnid());
				publishUdirChkResponse(resp, reqchk);
				return;
			}

			if ("COMPLAINT".equalsIgnoreCase(reqchk.subtype) && ("N".equalsIgnoreCase(tranlog.getComplaintRaised())
					|| !StringUtils.hasText(tranlog.getComplaintRaised()))) {
				log.info("{}::{} Complaint not raised for orgTxnid:{}", reqchk.txnid,reqchk.reqTrace.apiName,tranlog.getTxnid());
				resp.setCode("01");
				resp.setResult("COMPLIENT NOT RAISED");
				reqchk.reqTrace.addNewEntry("COMPLAINT_NOT_RAISED");
				resp.setRrn(reqchk.rrn);
				if (StringUtils.hasText(tranlog.getTxnid()))
					resp.setTxnid(tranlog.getTxnid());
				publishUdirChkResponse(resp, reqchk);
				return;
			}

			if ("Y".equalsIgnoreCase(reqchk.udir) && ("TXNDISPUTE".equalsIgnoreCase(reqchk.subtype))) {
				if (reqchk.crn != null) {
					UdirComplaintTranlog complaint = udirComplaintTranlogService.findByCrn(reqchk.crn);
					if ("Y".equalsIgnoreCase(reqchk.udir) && ("TXNDISPUTE".equalsIgnoreCase(reqchk.subtype))&& complaint != null) {
						log.warn("{}::{} Complaint found for subtype:{} for orgTxnid:{} ",reqchk.txnid,reqchk.reqTrace.apiName,reqchk.subtype,tranlog.getTxnid());
						resp.setRequest_id(reqchk.request_id);
						resp.setRrn(reqchk.rrn);
						resp.setCrn(reqchk.crn);

						resp.setRespadjcode(complaint.getRespadjcode() != null ? complaint.getRespadjcode()
								: complaint.getReqadjcode());
						resp.setRespadjflag(complaint.getRespadjflag() != null ? complaint.getRespadjflag()
								: complaint.getReqadjflag());
						resp.setRespadjamount(complaint.getRespadjamount());
						if (StringUtils.hasText(tranlog.getTxnid()))
							resp.setTxnid(tranlog.getTxnid());
						publishUdirChkResponse(resp, reqchk);
						return;
					}
				}
			}

			switch (reqchk.subtype.toUpperCase()) {
			case "TXNDISPUTE":
			case "COMPLAINT":
				if (tranlog.getAdjcode() != null && tranlog.getAdjflag() != null && "Y".equalsIgnoreCase(reqchk.udir)) {
					log.warn("{}::{} found AdjCode:{} AdjFlag:{} udir:{} for orgTxnid:{}",reqchk.txnid,reqchk.reqTrace.apiName,tranlog.getAdjcode(),tranlog.getAdjflag(),reqchk.udir,tranlog.getTxnid());
					resp.setRequest_id(reqchk.request_id);
					resp.setRrn(reqchk.rrn);
					resp.setCrn(reqchk.crn);
					resp.setRespadjcode(tranlog.getAdjcode());
					resp.setRespadjflag(tranlog.getAdjflag());
					resp.setRespadjamount(tranlog.getAdjamount());
					resp.setAdjremarks(tranlog.getAdjremarks());
					if (StringUtils.hasText(tranlog.getTxnid())) {
						resp.setTxnid(tranlog.getTxnid());
					}
					publishUdirChkResponse(resp, reqchk);
					return;
				}
				break;
			}
			
			String udirTxnid=reqchk.txnid;
			UdirComplaintTranlog complaint = null;
			if(!reqchk.subtype.equalsIgnoreCase("TXNDISPUTE")) {
			  complaint = udirComplaintTranlogService.findByOrgTxnid(tranlog.getTxnid());
				if (complaint == null || complaint.getTxnid()==null) {
					log.info("{}::{} Complaint not found in Udir Complaint table for orgTxnId:{}", reqchk.txnid,reqchk.reqTrace.apiName,tranlog.getTxnid());
					reqchk.reqTrace.addNewEntry("COMPLAINT_NOT_FOUND");
					resp.setCode("045");
					resp.setResult("Complaint not Found");
					publishUdirChkResponse(resp, reqchk);
					return;
				}
				udirTxnid=complaint.getTxnid();		
			}		
			prepareAndSendUdirReqChkTxn.prepareReqChkTxn(tranlog,reqchk,udirTxnid);
		} catch (MessageBuilderException e) {
			log.error("{}::{} Exception while vlidating UDIR ReqChkTxn for NPCI details :", reqchk.txnid,reqchk.reqTrace.apiName, e);
			reqchk.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}catch (Exception e) {
			log.error("{}::{} Exception in tranlogValidation details:", reqchk.txnid, reqchk.reqTrace.apiName,e);
			reqchk.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
	   }
	}
}
