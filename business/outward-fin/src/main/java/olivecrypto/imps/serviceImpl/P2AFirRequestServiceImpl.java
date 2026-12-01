package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.lang.Nullable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.service.AmountCheckService;
import olivecrypto.imps.service.DailyMaxLimitsValidation;
import olivecrypto.imps.service.P2AFirRequestService;
import olivecrypto.imps.service.P2APaymentService;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSValidationException;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used to validating the parameters,amount,dailyLimitsCheck for P2AFIR ReqPay
 */
@Service
@Slf4j
public class P2AFirRequestServiceImpl extends PublishResponseService implements P2AFirRequestService{
	
	ParameterValidationService parameterValidationService;
	ServiceProviderService serviceProviderService;
	LogReqServerIpAndport reqServerIpAndport;
	CreateImpsTranLog dbService;
	TranLogService tranlogService;
	PropertyService propertyService;
	P2APaymentService p2aPaymentService;
	ObjectMapper objectMapper;
	AmountCheckService amountCheckService;
	DailyMaxLimitsValidation dailyMaxLimitsValidation;


	public P2AFirRequestServiceImpl(@Nullable ParameterValidationService parameterValidationService,
			ObjectMapper objectMapper, AmountCheckService amountCheckService,
			ServiceProviderService serviceProviderService, PropertyService propertyService,
			LogReqServerIpAndport reqServerIpAndport, CreateImpsTranLog dbService, TranLogService tranlogService,
			P2APaymentService p2aPaymentService, DailyMaxLimitsValidation dailyMaxLimitsValidation) {
		this.parameterValidationService = parameterValidationService;
		this.dbService = dbService;
		this.serviceProviderService = serviceProviderService;
		this.reqServerIpAndport = reqServerIpAndport;
		this.tranlogService = tranlogService;
		this.propertyService = propertyService;
		this.p2aPaymentService = p2aPaymentService;
		this.objectMapper = objectMapper;
		this.amountCheckService = amountCheckService;
		this.dailyMaxLimitsValidation = dailyMaxLimitsValidation;
	}
	@Async
	@Override
	public void processP2AFirReqPay(P2AOutwardRequest req, DeferredResult<P2FirResponse> dr) {
		try {
			req.reqTrace.contextMap.put("ONUSOFFUS","OFFUS");;
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			Object spObj = req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);		
			if (spObj == null) { log.warn("{}::{} ServiceProvider not reached to outward", req.reqTrace.apiName, req.reqTrace.txnId); return; }		
			ServiceProvider serviceProvider =objectMapper.convertValue(spObj, ServiceProvider.class);
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(),req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE,new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			parameterValidationService.validateFIRDatabeforeReqLogCapture(req);
			dbService.saveP2AFirReqData(req);
			parameterValidationService.parameterValidationP2AFirReqPay(req);
		    TranLog tranLog=tranlogService.save(dbService.saveinTranlogFir(req));
		    req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
		    amountCheckService.amountCheck(tranLog);
		    dailyMaxLimitsValidation.validateDailyMaxLimits(req.reqTrace);
		    postPositiveAckFir(dr, req, tranLog);
		    p2aPaymentService.processP2APayment(req);
		} catch (IMPSValidationException e) {
			log.warn("{}::{} P2AFir payment request failed while fields validation :{}", req.reqTrace.apiName, req.reqTrace.txnId, e.getDescription());
			publishP2AFirErrorMspResponse(req, e.getCode(), e.getDescription(), e.getRequestId());
		}
		catch (IMPSException e) {
			log.warn("{}::{} process P2AFir ReqPay decline  error:{},",req.reqTrace.apiName,req.reqTrace.txnId, e.getDescription());
			publishP2AResponse(e.getCode(), e.getDescription(), req);
		} catch (Exception e) {
			log.error("{}::{} Exception while process P2AFirReqPay error:{},",req.reqTrace.apiName,req.reqTrace.txnId, e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}

		
	}
}
