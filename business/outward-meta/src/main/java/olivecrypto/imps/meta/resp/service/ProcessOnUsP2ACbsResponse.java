package olivecrypto.imps.meta.resp.service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.service.AccTypeValidationService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Component
public class ProcessOnUsP2ACbsResponse extends PublishResponseService {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	NameInquiryDbService dbService;
	ResultCodeService resultCodeService;
	NameEnqTranlogService nameEnqTranlogService;
	AccTypeValidationService accTypeValidationService;
	PropertyService propertyService;

	public ProcessOnUsP2ACbsResponse(NameInquiryDbService dbService, ResultCodeService resultCodeService,
			NameEnqTranlogService nameEnqTranlogService, AccTypeValidationService accTypeValidationService,
			PropertyService propertyService) {
		this.dbService = dbService;
		this.resultCodeService = resultCodeService;
		this.nameEnqTranlogService = nameEnqTranlogService;
		this.accTypeValidationService = accTypeValidationService;
		this.propertyService = propertyService;
	}

	public void processOnusP2ACbsNameInquiryResponse(String response, P2ANamingInquiryRequest req) {
		log.info("{} :: {} processing OnusP2ACbsNameInquiryResponse : {}",req.reqTrace.txnId,req.reqTrace.apiName,response);
		req.reqTrace.addNewEntry("PROCESSING CBSRESPONSE");
		String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
		String[] s = null;
		String reason = ReqTraceFields.SYSTEM_MALFUNCTION;
		String tranInfo = (String) req.reqTrace.contextMap.get("TRANINFO");
		try {
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			NameEnqTranlog enqTranlog =dbService.saveinTranlog(req);
			if (response != null) {
				reason = dbService.reason(rc);
				String timeoutResponseCodes = propertyService.find("imps", "timeoutresponserodes").getPropertyValue();
				List<String> asList = Arrays.asList(timeoutResponseCodes.split(","));
				if (ResultCode.APPROVED.equals(rc)) {
					s = new String[3];
					s[0] = response.substring(6, 11);//schem Type
					s[1] = response.substring(45, 65);//Bene Name
					s[2] = response.substring(0, 6);//schem Code
				} else {
					if (asList.contains(rc)) {
						enqTranlog.setAuxrc(rc);
						nameEnqTranlogService.save(enqTranlog);
						publishP2AResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, req);
						req.reqTrace.responsecode=rc;
						req.reqTrace.result= ReqTraceFields.TIMEOUT;
						req.reqTrace.addNewEntry("CBSRESPONSE DECLINED");
						req.reqTrace.log();
						return;
					}
					enqTranlog.setStatus(ReqTraceFields.FAILURE);
					enqTranlog.setAuxrc(rc);
					nameEnqTranlogService.save(enqTranlog);
					publishP2AResponse(rc, reason, req);
					req.reqTrace.addNewEntry("CBSRESPONSE DECLINED");
					req.reqTrace.responsecode = rc;
					req.reqTrace.log();
					return;
				}
			}
			if (s == null) {
				nameEnqTranlogService.save(enqTranlog);
				req.reqTrace.addNewEntry("CBS RESPONSE NULL DECLINING WITH 96");
				publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, "Invalid Bene Account", req);
				req.reqTrace.responsecode = ResultCode.SYSTEM_MALFUNCTION;
				req.reqTrace.log();
				return;
			}
			int length = s.length;
			if (length == 3) {
				rc = ResultCode.APPROVED;
			} else {
				rc = s[0];
			}
			enqTranlog.setStatus("COMPLETED");
			if (s[1] != null)
				enqTranlog.setBeneName(s[1]);
			enqTranlog.setResponseCode(rc);
			enqTranlog.setTxnDate(new Date());
			enqTranlog.setTranInfo(tranInfo);
			if (reason == null)
				if (ResultCode.APPROVED.equals(rc)) {
					reason = ReqTraceFields.SUCCESS;
				} else {
					reason =ReqTraceFields.SYSTEM_MALFUNCTION;
				}
			req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, s[1]);
			String accType = this.accTypeValidationService.accountTypeValidations(s[2], req.reqTrace);
			req.reqTrace.contextMap.put("BENEACCTYPE", accType);
			enqTranlog.setBeneficiaryacctype(accType);
			req.reqTrace.addNewEntry("UPDATING NAMEENQTRANLOG");
			nameEnqTranlogService.save(enqTranlog);
			req.reqTrace.addNewEntry("SENDING RESPONSE TO CHANNEL");
			successPublishP2AResponse(req, rc, reason);
			req.reqTrace.responsecode = rc;
			req.reqTrace.log();
			
		} catch (Exception e) {
			log.error("{} :: {} Exception in Naming Enquiry to CBS for rrn:{} and details:{}",req.reqTrace.apiName, req.reqTrace.txnId, rrn, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
}
