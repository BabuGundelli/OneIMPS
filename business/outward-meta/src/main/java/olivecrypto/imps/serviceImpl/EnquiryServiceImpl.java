package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.service.EnquiryService;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.ProcessEnquiryReq;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class EnquiryServiceImpl extends PublishResponseService implements EnquiryService {

	ParameterValidationService validationService;
	TranLogService tranLogService;
	TranRequestLogService requestLogService;
	ServiceProviderService providerService;
	ProcessEnquiryReq processEnquiryReq;
	LogReqServerIpAndport reqServerIpAndport;
	
	public EnquiryServiceImpl(ParameterValidationService validationService, TranLogService tranLogService,
			TranRequestLogService requestLogService, ServiceProviderService providerService,
			ProcessEnquiryReq processEnquiryReq, LogReqServerIpAndport reqServerIpAndport) {
		this.validationService = validationService;
		this.tranLogService = tranLogService;
		this.requestLogService = requestLogService;
		this.providerService = providerService;
		this.processEnquiryReq = processEnquiryReq;
		this.reqServerIpAndport = reqServerIpAndport;
	}

	@Override
	@Async
	public void processP2AEnquiry(P2AEnquiryRequest req) {
		try {
			log.info("{} :: {} processP2AEnquiry Request ",req.reqTrace.txnId,req.reqTrace.apiName);
			req.reqTrace.addNewEntry(IMPSReqTrace.REQ_TAKEN);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			validationService.parameterValidationP2AEnq(req);
			req.reqTrace.addNewEntry("SEARCHING IN TRANLOG");
			TranLog tranLog = tranLogService
					.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(req.requestid,req.remittermmid, req.remittermobilenumber, "48");
			ServiceProvider sp = providerService.getByMSPId(req.mspid);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);
			if (tranLog == null) {
				req.reqTrace.addNewEntry("RECORDS NOT FOUND IN TRANLOG");
				req.reqTrace.addNewEntry("SEARCHING IN IMPS_REQUESTLOG");
				TranRequestLog requestLog = requestLogService.findByRequestId(req.requestid);
				if (requestLog == null) {
					req.reqTrace.addNewEntry("SAVING IN IMPS_REQUESTLOG");
					try {
						TranRequestLog tr = new TranRequestLog();
						tr.setRequestId(req.requestid);
						tr.setServiceProviderId(req.mspid);
						tr.setRemittorMobileNumber(req.remittermobilenumber);
						tr.setRemittorMMID(req.remittermmid);
						tr.setTxnDate(new Date());
						tr.setStatus(ResultCode.NOREQUESTAVAILABLE);
						requestLogService.save(tr);
					} catch (Exception e) {
						log.error("Exception in Saving in tbl_imps_requestlog table for request id:{} exception:{}",req.requestid, e);
					}
					req.reqTrace.addNewEntry("DECLINED WITH RM0");
					publishEnquiryResponse(ResultCode.NOREQUESTAVAILABLE, req);
					return;
				}
				req.reqTrace.contextMap.put(ReqTraceFields.TRANREQUESTLOG, requestLog);
				processEnquiryReq.processP2AEnquiryRequest(req);
				return;
			}
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			processEnquiryReq.processP2AEnquiryRequest(req);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing P2AEnquiryRequest",req.reqTrace.txnId,req.reqTrace.apiName);
			publishEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
		}
	}

	@Override
	@Async
	public void processP2PEnquiry(P2PEnquiryRequest req) {
		try {
			log.info("{} :: {} processP2PEnquiry Request ",req.reqTrace.txnId,req.reqTrace.apiName);
			req.reqTrace.addNewEntry(IMPSReqTrace.REQ_TAKEN);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			validationService.parameterValidationP2PEnq(req);
			req.reqTrace.addNewEntry("SEARCHING IN TRANLOG");
			TranLog tranLog = tranLogService.findByRequestIdAndRemittorMMIDAndRemittorMobileNumberAndTranTypeOrderByRequestIdAsc(req.requestid,req.remittermmid, req.remittermobilenumber, "45");
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			ServiceProvider sp = providerService.getByMSPId(req.mspid);
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);
			if (tranLog == null) {
				req.reqTrace.addNewEntry("RECORDS NOT FOUND IN TRANLOG");
				req.reqTrace.addNewEntry("SEARCHING IN IMPS_REQUESTLOG");
				TranRequestLog requestLog = requestLogService.findByRequestId(req.requestid);
				if (requestLog == null) {
					req.reqTrace.addNewEntry("SAVING IN IMPS_REQUESTLOG");
					try {
						TranRequestLog tr = new TranRequestLog();
						tr.setRequestId(req.requestid);
						tr.setServiceProviderId(req.mspid);
						tr.setRemittorMobileNumber(req.remittermobilenumber);
						tr.setRemittorMMID(req.remittermmid);
						tr.setTxnDate(new Date());
						tr.setStatus(ResultCode.NOREQUESTAVAILABLE);
						requestLogService.save(tr);
					} catch (Exception e) {
						log.error("Exception in Saving in tbl_imps_requestlog table for request id:{} exception:{}",req.requestid, e);
					}
					req.reqTrace.addNewEntry("DECLINED WITH RM0");
					publishP2PEnquiryResponse(ResultCode.NOREQUESTAVAILABLE, req);
					return;
				}
				req.reqTrace.contextMap.put(ReqTraceFields.TRANREQUESTLOG, requestLog);
				processEnquiryReq.processP2PEnquiryRequest(req);
				return ;
			}
			req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			processEnquiryReq.processP2PEnquiryRequest(req);			
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing P2PEnquiryRequest",req.reqTrace.txnId,req.reqTrace.apiName);
			publishP2PEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
		}
	}
}
