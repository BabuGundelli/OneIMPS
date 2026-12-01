package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.checkstatus.service.P2AChkStatusHandlerService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.service.AmountCheckService;
import olivecrypto.imps.service.CummulativeLimitService;
import olivecrypto.imps.service.DailyMaxLimitsValidation;
import olivecrypto.imps.service.FindNbinService;
import olivecrypto.imps.service.P2APaymentService;
import olivecrypto.imps.service.P2ARequestService;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.ProcessPayService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.DateUtils;
import olivecrypto.imps.util.IMPSValidationException;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used to validating the parameters,amount,Nbin,cummulative limits for P2A ReqPay
 * And also validating the CheckStatus parameters ,tranlog and requestLog 
 */
@Slf4j
@Service
public class P2ARequestServiceImpl extends PublishResponseService implements P2ARequestService {

	ParameterValidationService parameterValidationService;
	FindNbinService findNbinService;
	ServiceProviderService serviceProviderService;
	ProcessPayService processPayService;
	LogReqServerIpAndport reqServerIpAndport;
	CreateImpsTranLog dbService;
	CummulativeLimitService limitService;
	TranLogService tranlogService;
	P2APaymentService p2aPaymentService;
	PropertyService propertyService;
	TranRequestLogService requestLogService;
	P2AChkStatusHandlerService checkStatusReq;
	ObjectMapper objectMapper;
	AmountCheckService amountCheckService;
	DailyMaxLimitsValidation dailyMaxLimitsValidation;
	
	public P2ARequestServiceImpl(@Nullable ParameterValidationService parameterValidationService, @Nullable FindNbinService findNbinService,AmountCheckService amountCheckService,
			ServiceProviderService serviceProviderService, @Nullable ProcessPayService processPayService,
			LogReqServerIpAndport reqServerIpAndport, CreateImpsTranLog dbService, CummulativeLimitService limitService,ObjectMapper objectMapper,
			TranLogService tranlogService, @Nullable P2APaymentService p2aPaymentService, PropertyService propertyService,TranRequestLogService requestLogService,P2AChkStatusHandlerService checkStatusReq,DailyMaxLimitsValidation dailyMaxLimitsValidation) {
		this.parameterValidationService = parameterValidationService;
		this.findNbinService = findNbinService;
		this.serviceProviderService = serviceProviderService;
		this.processPayService = processPayService;
		this.reqServerIpAndport = reqServerIpAndport;
		this.dbService = dbService;
		this.limitService = limitService;
		this.tranlogService = tranlogService;
		this.p2aPaymentService = p2aPaymentService;
		this.propertyService = propertyService;
		this.requestLogService=requestLogService;
		this.checkStatusReq=checkStatusReq;
		this.objectMapper=objectMapper;
		this.amountCheckService=amountCheckService;
		this.dailyMaxLimitsValidation=dailyMaxLimitsValidation;
	}

	@Override
	@Async
	public void processP2AReqPay(P2AOutwardRequest req, DeferredResult<P2AResponse> dr) {
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			Object spObj = req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);		 
			if (spObj == null) { log.info("{}::{} ServiceProvider not reached to outward", req.reqTrace.txnId, req.reqTrace.apiName); return; }		
			ServiceProvider serviceProvider =objectMapper.convertValue(spObj, ServiceProvider.class);
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(),req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE,new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			parameterValidationService.validateDatabeforeReqLogCapture(req);
			dbService.saveP2AReqData(req);
			parameterValidationService.parameterValidationP2AReqPay(req);
			findNbinService.findNbin(req.reqTrace);
			TranLog tranLog = tranlogService.save(dbService.saveinTranlog(req));
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		    amountCheckService.amountCheck(tranLog);
		    dailyMaxLimitsValidation.validateDailyMaxLimits(req.reqTrace);
		    //only offus scenarios validating the cumulativeLimits
		    if("P2AO".equalsIgnoreCase(tranLog.getTraninfo())) {
		    	limitService.cummulativeValidation(tranLog, req.reqTrace);
		    }else {
		    	log.info("{}::{} P2A Onus transaction, skipping cummulative limit validation", req.reqTrace.txnId, req.reqTrace.apiName);
		    }
		    postPositiveAck(dr,req, tranLog);
			p2aPaymentService.processP2APayment(req);
		} catch (IMPSValidationException e) {
			log.warn("{}::{} P2A payment request failed while prameter validation :{}", req.reqTrace.apiName, req.reqTrace.txnId, e.getDescription());
			returnP2AErrorMspResponse(req, e.getCode(), e.getDescription(), e.getRequestId(),dr);
		} catch(IMPSException e) {
			log.error("{}::{} processing P2A ReqPay decline error :{}",req.reqTrace.apiName,req.reqTrace.txnId,e.getDescription());
			publishP2AResponse(e.getCode(),e.getDescription(), req);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing processP2AReqPay details :{}",req.reqTrace.txnId,req.reqTrace.apiName,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}

	@Override
	public void processP2AReqChkTxn(P2ACheckStatus req, DeferredResult<P2AResponse> dr) {    
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			parameterValidationService.parameterValidationP2AcheckStatus(req);
			/**
			 * Combined tranlog fetching for both UBI and AXIS
			 * */
			TranLog tranLog = tranlogService.fetchTranlog(req.requestid,req.mspid,"48",req.remittermmid,req.remittermobilenumber);
			if (tranLog == null) {
				req.reqTrace.addNewEntry("TRANLOG_NOT_FOUND");
				log.info("{}::{} TranLog Not Found ",req.reqTrace.txnId,req.reqTrace.apiName);
				TranRequestLog findByRequestId = requestLogService.findByRequestId(req.requestid);
				if (findByRequestId == null) {
					log.info("{}::{} RequestLog Not Found ",req.reqTrace.txnId,req.reqTrace.apiName);
					req.reqTrace.addNewEntry("REQUESTLOG_NOT_FOUND");
					dbService.generateRequestLog(req.mspid, req.requestid, req.remittermmid, req.remittermobilenumber,req.reqTrace);
					throw new IMPSValidationException(ResultCode.NOREQUESTAVAILABLE, "NOREQUESTAVAILABLE", req.requestid);
				}
				req.reqTrace.addNewEntry("REQUESTLOG_FOUND");
				if (null == findByRequestId.getStatus()) {
					req.reqTrace.addNewEntry("REQUESTLOG_STATUS_NULL");
					log.info("{}::{} current time  in requestlog :{} " ,req.reqTrace.txnId ,req.reqTrace.apiName, new Date());
					if (new Date().before(DateUtils.addHours(findByRequestId.getTxnDate(), 5))) {
						log.info("{}::{} Date is before 5 hrs of txn Date of requestlog,sending 91 ",req.reqTrace.txnId,req.reqTrace.apiName);
						throw new IMPSValidationException(ResultCode.ISSUER_INOPERATIVE, "ISSUER_INOPERATIVE", req.requestid);
					} else {
						log.info("{}::{} Date is greater than 5 hrs of txn Date of requestlog,sending FLD",req.reqTrace.txnId,req.reqTrace.apiName);
						findByRequestId.setStatus(ResultCode.DATEGREATERTHAN5HRS); 
						requestLogService.save(findByRequestId);
						throw new IMPSValidationException(ResultCode.DATEGREATERTHAN5HRS, "DATEGREATERTHAN5HRS", req.requestid);
					}

				} else {
					log.info("{}::{} Request Log found with status:{}", req.reqTrace.apiName, req.reqTrace.txnId,findByRequestId.getStatus());
					throw new IMPSValidationException(findByRequestId.getStatus(), reason(findByRequestId.getStatus()), req.requestid);
				}
			}
			postPositiveAck(dr,req, tranLog);
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			req.reqTrace.addNewEntry("TRANLOG_FOUND");
			String rc = tranLog.getReconResponseCode();
			rc = (rc != null) ? rc : (tranLog.getResponsecode() != null ? tranLog.getResponsecode() : ResultCode.ISSUER_INOPERATIVE);
			if(tranLog.getRrn()!=null)
				req.reqTrace.contextMap.put(ReqTraceFields.RRN,tranLog.getRrn());
			if(tranLog.getBenename()!=null)
				req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, tranLog.getBenename());
			if(ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(rc)) {
				checkStatusReq.processP2ACheckStatusReq(req);
				return;
			}
			publishCheckResponse(rc, req.reqTrace);
		} catch (IMPSValidationException e) {
			log.warn("{} :: {} CheckStatus Transaction got failed while processing error:{}", req.reqTrace.apiName, req.reqTrace.txnId,e.getDescription());
			publishP2AcheckErrorMsp(req, e.getCode(), e.getDescription(), e.getRequestId());
		} catch (IMPSException e) {
			log.warn("{} :: {} CheckStatus Transaction got failed while processing error:{}", req.reqTrace.apiName, req.reqTrace.txnId,e.getDescription());
			publishCheckResponse(e.getCode(), req.reqTrace);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing processP2AReqPay details :",req.reqTrace.txnId,req.reqTrace.apiName,e);
		}
	}
}
