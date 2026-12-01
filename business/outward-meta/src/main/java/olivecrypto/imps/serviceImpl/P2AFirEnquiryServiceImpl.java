package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.service.P2AFirEnquiryService;
import olivecrypto.imps.service.ProcessP2AFirEnquiryReq;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class P2AFirEnquiryServiceImpl extends PublishResponseService implements P2AFirEnquiryService {

	private static final Logger log = LoggerFactory.getLogger(P2AFirEnquiryServiceImpl.class);

	TranLogService tranLogService;
	TranRequestLogService requestLogService;
	ServiceProviderService providerService;
	ProcessP2AFirEnquiryReq processP2AFirEnquiryReq;
	LogReqServerIpAndport reqServerIpAndport;
	
	public P2AFirEnquiryServiceImpl(TranLogService tranLogService, TranRequestLogService requestLogService,
			ServiceProviderService providerService, ProcessP2AFirEnquiryReq processP2AFirEnquiryReq, LogReqServerIpAndport reqServerIpAndport) {
		this.tranLogService = tranLogService;
		this.requestLogService = requestLogService;
		this.providerService = providerService;
		this.processP2AFirEnquiryReq = processP2AFirEnquiryReq;
		this.reqServerIpAndport = reqServerIpAndport;
	}

	@Async
	@Override
	public void processP2AFirEnquiry(P2AFirEnquiryRequest req) {
		try {
			req.reqTrace.addNewEntry(IMPSReqTrace.REQ_TAKEN);
			log.info("{} :: {} process P2AFirEnquiry Request ", req.reqTrace.txnId, req.reqTrace.apiName);
			req.reqTrace.addNewEntry("START PROCESSING P2AFIRENQUIRY REQUEST");
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			req.reqTrace.addNewEntry("VALIDATING PARAMS");
			if (req.remittermobilenumber.length() == 10)
				req.remittermobilenumber = "91" + req.remittermobilenumber;
			
			req.reqTrace.addNewEntry("SEARCHING IN TRANLOG");
			TranLog tranLog = tranLogService.findByRequestIdAndRemmitterMMIDAndRemmitterMobileNumber(req.requestid,req.remittermmid, req.remittermobilenumber);
			ServiceProvider sp = providerService.getByMSPId(req.mspid);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, sp);
			if (tranLog == null) {
				req.reqTrace.addNewEntry("RECORDS NOT FOUND IN TRANLOG");
				req.reqTrace.addNewEntry("SEARCHING IN IMPS_REQUESTLOG");
				log.info("TRANLOG IS NOT FOUND WITH REQUEST ID : {}", req.requestid);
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
						log.info("Inserted new record into TBL_IMPS_REQUESTLOG for requestId={}", req.requestid);
					} catch (Exception e) {
						log.error("Exception in Saving in tbl_imps_requestlog table for request id:{} exception:{}",req.requestid, e);
					}
					req.reqTrace.addNewEntry("DECLINED WITH RM0");
					publishP2AFirEnquiryResponse(ResultCode.NOREQUESTAVAILABLE, req);
				} else {
					log.info("Found requestLog for requestId={}, proceeding to process", req.requestid);
					req.reqTrace.contextMap.put(ReqTraceFields.TRANREQUESTLOG, requestLog);
					processP2AFirEnquiryReq.processP2AFirEnquiryRequest(req);
				}
			} else {
				log.info("Found tranLog for requestId={}, proceeding to process", req.requestid);
				req.reqTrace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
				processP2AFirEnquiryReq.processP2AFirEnquiryRequest(req);
			}
		} catch (Exception e) {
			log.error("Exception occurred while processing requestId={}, error={}", req.requestid,e);	
			publishP2AFirEnquiryResponse(ResultCode.SYSTEM_MALFUNCTION, req);
		}
	}
}
