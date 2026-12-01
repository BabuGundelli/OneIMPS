package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.checkstatus.service.P2PChkStatusHandlerService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.AmountCheckService;
import olivecrypto.imps.service.CummulativeLimitService;
import olivecrypto.imps.service.DailyMaxLimitsValidation;
import olivecrypto.imps.service.FindNbinService;
import olivecrypto.imps.service.P2PPaymentService;
import olivecrypto.imps.service.P2PRequestService;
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
 * This class is used to validating the parameters,amount,Nbin,cummulative limits for P2P ReqPay
 * And also validating the CheckStatus parameters ,tranlog and requestLog 
 */
@Service
@Slf4j
public class P2PRequestServiceImpl extends PublishResponseService implements P2PRequestService {

	ParameterValidationService parameterValidationService;
	FindNbinService findNbinService;
	ServiceProviderService serviceProviderService;
	ProcessPayService processPayService;
	LogReqServerIpAndport reqServerIpAndport;
	CreateImpsTranLog dbService;
	TranLogService tranLogService;
	P2PPaymentService paymentService;
	TranRequestLogService requestLogService;
	P2PChkStatusHandlerService checkStatusReq;
	PropertyService propertyService;
	CummulativeLimitService limitService;
	ObjectMapper objectMapper;
	AmountCheckService amountCheckService;
	DailyMaxLimitsValidation dailyMaxLimitsValidation;
	
	public P2PRequestServiceImpl(@Nullable ParameterValidationService parameterValidationService, @Nullable FindNbinService findNbinService,ObjectMapper objectMapper,AmountCheckService amountCheckService,
			ServiceProviderService serviceProviderService, @Nullable ProcessPayService processPayService,P2PPaymentService paymentService, PropertyService propertyService, CummulativeLimitService limitService,
			LogReqServerIpAndport reqServerIpAndport, CreateImpsTranLog dbService,TranLogService tranlogService,TranRequestLogService requestLogService,P2PChkStatusHandlerService checkStatusReq,DailyMaxLimitsValidation dailyMaxLimitsValidation) {
		this.parameterValidationService = parameterValidationService;
		this.dbService = dbService;
		this.processPayService = processPayService;
		this.findNbinService = findNbinService;
		this.serviceProviderService = serviceProviderService;
		this.reqServerIpAndport = reqServerIpAndport;
		this.tranLogService=tranlogService;
		this.paymentService=paymentService;
		this.requestLogService=requestLogService;
		this.checkStatusReq=checkStatusReq;
		this.propertyService=propertyService;
		this.limitService = limitService;
		this.objectMapper=objectMapper;
		this.amountCheckService=amountCheckService;
		this.dailyMaxLimitsValidation=dailyMaxLimitsValidation;
	}

	@Override
	@Async
	public void processP2PReqPay(P2POutwardRequest req, DeferredResult<P2PResponse> dr) {
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(),req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE,new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			Object spObj = req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);	
			if (spObj == null) { log.info("{}::{} ServiceProvider not reached to outward", req.reqTrace.txnId, req.reqTrace.apiName); return; }		
			ServiceProvider sp =objectMapper.convertValue(spObj, ServiceProvider.class);
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);
			dbService.saveP2PReqData(req);
			parameterValidationService.parameterValidationP2PReqPay(req);
			findNbinService.findNbin(req.reqTrace);
			TranLog tranLog = tranLogService.save(dbService.saveinTranlogP2PReq(req));
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		    amountCheckService.amountCheck(tranLog);
		    dailyMaxLimitsValidation.validateDailyMaxLimits(req.reqTrace);
		    //only offus scenarios validating the cumulativeLimits
		    if("P2PO".equalsIgnoreCase(tranLog.getTraninfo())) {
		    	limitService.cummulativeValidation(tranLog, req.reqTrace);
		    }else {
		    	log.info("{}::{} P2P Onus transaction, skipping cummulative limit validation", req.reqTrace.txnId, req.reqTrace.apiName);
		    }
		    postPositiveAck(dr, req, tranLog);
			paymentService.processP2PPayment(req);
		} catch (IMPSValidationException e) {
			log.warn("{}::{} P2P payment request failed while fields validation :{}", req.reqTrace.apiName, req.reqTrace.txnId, e.getDescription());
			publishP2PErrorMspResponse(req, e.getCode(), e.getDescription(), e.getRequestId());
		} catch (IMPSException e) {
			log.warn("{}::{} process P2P ReqPay decline error: {},",req.reqTrace.txnId,req.reqTrace.apiName,e.getDescription());
			publishP2PResponse(e.getCode(), e.getDescription(), req);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing P2PReqPay error:{}",req.txnid,req.reqTrace.apiName,e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}

	}

	@Override
	public void processP2PReqChkeckStatus(P2PCheckStatus req, DeferredResult<P2PResponse> dr) {
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			parameterValidationService.parameterValidationP2PcheckStatus(req);
			/**
			 * Combined tranlog fetching for both UBI and AXIS
			 * */
			TranLog tranLog = tranLogService.fetchTranlog(req.requestid,req.mspid,"45",req.remittermmid,req.remittermobilenumber);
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
					if (new Date().before(DateUtils.addHours(findByRequestId.getTxnDate(), 5))) {
						log.info("{}::{} Date is before 5 hrs of txn Date of requestlog,sending 91 ",req.reqTrace.txnId,req.reqTrace.apiName);
						throw new IMPSValidationException(ResultCode.ISSUER_INOPERATIVE, "ISSUER_INOPERATIVE", req.requestid);
					} else {
						log.info("{}::{} Date is greater than 5 hrs of txn Date of requestlog,sending FLD",req.reqTrace.txnId,req.reqTrace.apiName);
						findByRequestId.setStatus(ResultCode.DATEGREATERTHAN5HRS); // >24 --RM0
						requestLogService.save(findByRequestId);
						throw new IMPSValidationException(ResultCode.DATEGREATERTHAN5HRS, "DATEGREATERTHAN5HRS", req.requestid);
					}
				} else {
					log.info("{}::{} Request Log found with status:{}", req.reqTrace.apiName, req.reqTrace.txnId,findByRequestId.getStatus());
					throw new IMPSValidationException(findByRequestId.getStatus(), reason(findByRequestId.getStatus()), req.requestid);
				}
			}
			postPositiveAck(dr, req, tranLog);
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			req.reqTrace.addNewEntry("TRANLOG_FOUND");
			String rc = tranLog.getReconResponseCode();
			rc = (rc != null) ? rc : (tranLog.getResponsecode() != null ? tranLog.getResponsecode() : ResultCode.ISSUER_INOPERATIVE);
			if(tranLog.getRrn()!=null)
				req.reqTrace.contextMap.put(ReqTraceFields.RRN,tranLog.getRrn());
			if(tranLog.getBenename()!=null)
				req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, tranLog.getBenename());
			if(ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(rc)) {
				checkStatusReq.processP2PCheckStatusReq(req);
				return;
			}
			
			publishCheckResponse(rc, req.reqTrace);
		} catch (IMPSException e) {
			log.warn("{} :: {} CheckStatus Transaction got failed while processing :{} ", req.reqTrace.apiName, req.reqTrace.txnId, e.getDescription());
			publishCheckResponse(e.getCode(), req.reqTrace);
		} catch (IMPSValidationException e) {
			log.warn("{} :: {} CheckStatus Transaction got failed while processing :{}", req.reqTrace.apiName, req.reqTrace.txnId, e.getDescription());
			publishP2PcheckErrorMsp(req, e.getCode(), e.getDescription(), e.getRequestId());
		} catch (Exception e) {
			log.error("{}::{} Exception while processing processP2AReqPay details :",req.reqTrace.txnId,req.reqTrace.apiName,e);
		}
	}
}
