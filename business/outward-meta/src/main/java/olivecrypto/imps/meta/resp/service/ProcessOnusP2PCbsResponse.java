package olivecrypto.imps.meta.resp.service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.AccTypeValidationService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
public class ProcessOnusP2PCbsResponse extends PublishResponseService {

	private Logger log = LoggerFactory.getLogger(getClass());

	NameInquiryDbService dbService;
	NameEnqTranlogService enqTranlogService;
	PropertyService propertyService;
	AccTypeValidationService accTypeValidationService;

	public ProcessOnusP2PCbsResponse(NameInquiryDbService dbService, NameEnqTranlogService enqTranlogService,
			PropertyService propertyService, AccTypeValidationService accTypeValidationService) {
		this.dbService = dbService;
		this.enqTranlogService = enqTranlogService;
		this.propertyService = propertyService;
		this.accTypeValidationService = accTypeValidationService;
	}

	public void processOnusCbsP2PNameInquiryResponse(P2PNamingEnquiryRequest req, String response) {
		try {
			req.reqTrace.addNewEntry("PROCESSING CBSRESPONSE");
			String[] s = null;
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			String reason = ReqTraceFields.SYSTEM_MALFUNCTION;
			String tranInfo = (String) req.reqTrace.contextMap.get("TRANINFO");
			NameEnqTranlog nameEnqTranlog = new NameEnqTranlog();
			nameEnqTranlog = dbService.saveinTranlogP2PReq(nameEnqTranlog, req);
			if (StringUtils.hasText(response)) {
				String timeoutResponseCodes = propertyService.find("imps", "timeoutresponserodes").getPropertyValue();
				List<String> asList = Arrays.asList(timeoutResponseCodes.split(","));
				if (ResultCode.APPROVED.equals(rc)) {
					s = new String[3];
					s[0] = response.substring(6, 11);//schem Type
					s[1] = response.substring(45, 65);//Bene Name
					s[2] = response.substring(0, 6);//schem Code
					nameEnqTranlog.setAuxrc(rc);
				} else {
					if (asList.contains(rc)) {
						log.info("{}::{} response for cbs rc:{}", req.reqTrace.apiName, req.reqTrace.txnId, rc);
						enqTranlogService.save(nameEnqTranlog);
						publishP2PResponse(ResultCode.ISSUER_INOPERATIVE,ReqTraceFields.TIMEOUT, req);
						req.reqTrace.responsecode=rc;
						req.reqTrace.result= ReqTraceFields.TIMEOUT;
						req.reqTrace.addNewEntry("CBSRESPONSE DECLINED");
						req.reqTrace.log();
						return;
					}
					log.info("{}::{} response for cbs rc:{}",req.reqTrace.apiName, req.reqTrace.txnId, rc);
					nameEnqTranlog.setStatus(ReqTraceFields.FAILURE);
					nameEnqTranlog.setAuxrc(rc);
					enqTranlogService.save(nameEnqTranlog);
					publishP2PResponse(rc, reason(rc), req);
					req.reqTrace.addNewEntry("CBSRESPONSE DECLINED");
					req.reqTrace.responsecode = rc;
					req.reqTrace.log();
					return;
				}
			}
			if (s == null) {
				enqTranlogService.save(nameEnqTranlog);
				publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, "Invalid Bene Account", req);
				req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
				req.reqTrace.responsecode = ResultCode.SYSTEM_MALFUNCTION;
				req.reqTrace.log();
				return;
			}
			if (s[1] != null)
				nameEnqTranlog.setBeneName(s[1]);
			nameEnqTranlog.setResponseCode(rc);
			nameEnqTranlog.setTxnDate(new Date());
			nameEnqTranlog.setTranInfo(tranInfo);
			nameEnqTranlog.setStatus("COMPLETED");
			reason = dbService.reason(rc);
			String beneName = s[1];
			String accType = accTypeValidationService.accountTypeValidations(s[2], req.reqTrace);
			req.reqTrace.contextMap.put("BENEACCTYPE", accType);
			req.reqTrace.contextMap.put(ReqTraceFields.BENENAME, beneName);
			nameEnqTranlog.setBeneficiaryacctype(accType);
			req.reqTrace.addNewEntry("UPDATING NAMEENQTRANLOG");
			enqTranlogService.save(nameEnqTranlog);
			successPublishResponse(rc, reason, req);
			req.reqTrace.addNewEntry("SENDING RESPONSE TO CHANNEL");
			req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			req.reqTrace.responsecode = rc;
			req.reqTrace.log();
		} catch (Exception e) {
			log.error("{}::{} Exception while processing on us naming inquiry response from cbs details::{}", req.reqTrace.apiName, req.reqTrace.txnId, e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION,ReqTraceFields.SYSTEM_MALFUNCTION, req);
			req.reqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
		}
	}
}
