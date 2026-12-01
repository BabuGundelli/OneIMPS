package olivecrypto.imps.serviceImpl;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.ServiceProviderService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.meta.resp.service.NameInquiryDbService;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.FindNbinService;
import olivecrypto.imps.service.NamingEnquiryService;
import olivecrypto.imps.service.ParameterValidationService;
import olivecrypto.imps.service.ProcessNamingInquiryReqService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Slf4j
@Service
public class NamingEnquiryServiceImpl extends PublishResponseService implements NamingEnquiryService {

	ParameterValidationService parameterValidationService;
	FindNbinService findNbinService;
	NameInquiryDbService dbService;
	ProcessNamingInquiryReqService processNamingInquiryReqService;
	ServiceProviderService serviceProviderService;
	LogReqServerIpAndport reqServerIpAndport;

	public NamingEnquiryServiceImpl(ParameterValidationService parameterValidationService,
			FindNbinService findNbinService, NameInquiryDbService dbService,
			ProcessNamingInquiryReqService processNamingInquiryReqService,
			ServiceProviderService serviceProviderService, LogReqServerIpAndport reqServerIpAndport) {
		this.parameterValidationService = parameterValidationService;
		this.findNbinService = findNbinService;
		this.dbService = dbService;
		this.processNamingInquiryReqService = processNamingInquiryReqService;
		this.serviceProviderService = serviceProviderService;
		this.reqServerIpAndport = reqServerIpAndport;
	}

	@Async
	@Override
	public void processP2PNamingInquiry(P2PNamingEnquiryRequest req) {
		try {
			log.info("{} :: {} Processing P2PNamingInquiry", req.reqTrace.txnId, req.reqTrace.apiName);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			ServiceProvider serviceProvider = this.serviceProviderService.getByMSPId(req.mspid);
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
			dbService.saveP2PReqValAddData(req);
				boolean paramService =parameterValidationService.parameterValidationP2PNameEnq(req);
				if (paramService) {
					processNamingInquiryReqService.processNamingInquiryRequest(req);
				}
			
		}catch (IMPSException e) {
			log.warn("processP2PNamingInquiry decline : {},",e.getMessage());
			publishP2PResponse(e.getCode(), e.getDescription(), req);
			req.reqTrace.logTrace(e.getCode(), e.getDescription());
		}
		catch (Exception e) {
			log.error("{} :: {} Exception while processing P2PNamingInquiry :{}",req.reqTrace.txnId,req.reqTrace.apiName,e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	@Async
	@Override
	public void processP2ANamingInquiry(P2ANamingInquiryRequest req) {
		try {
			log.info("{} :: {} Processing P2ANamingInquiry", req.reqTrace.txnId, req.reqTrace.apiName);
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_START);
			reqServerIpAndport.logChannelIpAndPort(req.ipAddress + ":" + req.port, DateUtil.getDate().toString(), req.reqTrace);
			req.reqTrace.contextMap.put(ReqTraceFields.TXNDATE, new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date()));
			ServiceProvider serviceProvider = serviceProviderService.getByMSPId(req.mspid);
			req.reqTrace.contextMap.put(ReqTraceFields.SERVICEPROVIDER, serviceProvider);
			dbService.saveP2AReqValAddData(req);	
			boolean parameterValidation = parameterValidationService.parameterValidationP2ANameEnq(req);
			if (parameterValidation) {
				boolean onUsOffUsValidation = findNbinService.findNbin(req);
				if (onUsOffUsValidation)
					processNamingInquiryReqService.processNamingInquiryRequest(req);
			}
		}catch (IMPSException e) {
			log.warn("processP2ANamingInquiry decline : {},",e.getMessage());
			publishP2AResponse(e.getCode(), e.getDescription(), req);
			req.reqTrace.logTrace(e.getCode(), e.getDescription());
		} catch (Exception e) {
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
		}
	}
}
