package olivecrypto.imps.meta.resp.service;

import java.net.InetAddress;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.PostConstruct;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Component
public class NameInquiryDbService extends PublishResponseService {

	private Logger log = LoggerFactory.getLogger(getClass());

	NameEnqTranlogService nameEnqTranlogService;
	TranRequestLogService requestLogService;
	ResultCodeService resultCodeService;
	PropertyService propertyService;
	String ipAddress;
	private final ImpsProperties impsProperties;

	public NameInquiryDbService(NameEnqTranlogService nameEnqTranlogService, TranRequestLogService requestLogService,
			ResultCodeService resultCodeService, PropertyService propertyService,ImpsProperties impsProperties) {
		this.nameEnqTranlogService = nameEnqTranlogService;
		this.requestLogService = requestLogService;
		this.resultCodeService = resultCodeService;
		this.propertyService = propertyService;
		this.impsProperties=impsProperties;
	}

	@PostConstruct
	public void inti() {
		InetAddress ipAddr = null;
		try {
			ipAddr = InetAddress.getLocalHost();
			this.ipAddress = ipAddr.getHostAddress();
		} catch (Exception exception) {
		}
	}

	public void saveP2AReqValAddData(P2ANamingInquiryRequest req) throws IMPSException{
			req.reqTrace.addNewEntry("SAVING_IN_Request_tranlog START");
			if (requestLogService.findByRequestId(req.requestid) != null)
				 throw new IMPSException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
			TranRequestLog reqLog = new TranRequestLog();
			reqLog.setRequestId(req.requestid.trim());
			reqLog.setServiceProviderId(req.mspid.trim());
			reqLog.setBeneAccountNumber(req.beneaccno);
			reqLog.setBeneIFSC(req.beneifsc);
			reqLog.setRemarks(req.remarks);
			reqLog.setRemittorAccountNumber(req.remitteraccno);
			reqLog.setRemittorMMID(req.remittermmid.trim());
			reqLog.setRemittorMobileNumber(req.remittermobilenumber);
			reqLog.setRemittorName(req.remittername);
			reqLog.setTxnDate(new Date());
			reqLog.setAmount("0");
			requestLogService.save(reqLog);
			req.reqTrace.addNewEntry("SAVING_IN_Request_tranlog END");
		} 

	public NameEnqTranlog saveinTranlog(P2ANamingInquiryRequest req) {
		try {
			req.reqTrace.addNewEntry("SAVING IN NameEnqTranlog ");
			NameEnqTranlog enqTranlog = (NameEnqTranlog) req.reqTrace.contextMap.get(ReqTraceFields.NAMEENQTRANLOG);
			if (enqTranlog == null)
				enqTranlog = new NameEnqTranlog();
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String ipAddress = this.ipAddress;
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			log.info("saving Naming Enquiry request in tbl_imps_NameEnqTranLog table for requestId:{} for MSPID:{} and mcc:{}",new Object[] { req.requestid, req.mspid, sp.getMcc() });
			enqTranlog.setTranType("30");
			enqTranlog.setTranInfo("P2A");
			String bankname = propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			enqTranlog.setMid(bankname + bankname);
			enqTranlog.setTid(bankname + bankname);
			enqTranlog.setStan(stan);
			enqTranlog.setStatus(ReqTraceFields.PENDING);
			enqTranlog.setMspId(req.mspid);
			enqTranlog.setSource("IMPS");
			enqTranlog.setSourceIp(ipAddress);
			enqTranlog.setRemarks(req.remarks);
			enqTranlog.setTranChannel(req.tranchannel);
			enqTranlog.setRequestId(req.requestid);
			enqTranlog.setRrn(rrn);
			enqTranlog.setAuxrc(rc);
			enqTranlog.setBeneAccountNumber(req.beneaccno);
			enqTranlog.setBeneIFSC(req.beneifsc);
			enqTranlog.setBeneName("");
			enqTranlog.setRemittorAccountNumber(req.remitteraccno);
			enqTranlog.setRemittorMMID(req.remittermmid);
			enqTranlog.setRemittorMobileNumber(req.remittermobilenumber);
			enqTranlog.setRemittorName(req.remittername);
			enqTranlog.setRemmiterifsc(impsProperties.remitterIfsc());
			enqTranlog.setRemitteracctype(ReqTraceFields.SAVINGS);
			enqTranlog.setResponseCode(rc);
			enqTranlog.setTxnDate(new Date());
			enqTranlog.setTxnid(req.reqTrace.txnId);
			enqTranlog.setRemitterMcc(sp.getMcc());
			return enqTranlog;
		} catch (Exception e) {
			log.error("Exception in saving Naming Enquiry request for requestid :{} ,details:{}", req.requestid,e);
			return null;
		}
	}

	public boolean saveP2PReqValAddData(P2PNamingEnquiryRequest req) throws IMPSException{
			req.reqTrace.addNewEntry("SAVING IN TranRequestLog");
			if (requestLogService.findByRequestId(req.requestid) != null)
				 throw new IMPSException(ResultCode.DUPLICATE_TXN, ReqTraceFields.DUPLICATE_TXN);
			TranRequestLog reqLog = new TranRequestLog();
			reqLog.setRequestId(req.requestid);
			reqLog.setServiceProviderId(req.mspid);
			reqLog.setRemarks(req.remarks);
			reqLog.setRemittorAccountNumber(req.remitteraccntnum);
			reqLog.setRemittorMMID(req.remittermmid);
			reqLog.setRemittorMobileNumber(req.remittermobilenumber);
			reqLog.setRemittorName(req.remittername);
			reqLog.setTxnDate(new Date());
			reqLog.setAmount("0");
			requestLogService.save(reqLog);
			log.info("{}::{} Request details saved in tbl_imps_requestlog table for requestid:{}", req.requestid);
			return true;
	}

	public NameEnqTranlog saveinTranlogP2PReq(NameEnqTranlog enqTranLog, P2PNamingEnquiryRequest req) {
		try {
			req.reqTrace.addNewEntry("SAVING IN NameEnqTranlog ");
			if (enqTranLog == null)
				enqTranLog = new NameEnqTranlog();
			String beneName = (String) req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
			String rc = (String) req.reqTrace.contextMap.get(ReqTraceFields.RC);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			log.info("{}::{} saving Naming Enquiry request in tbl_imps_Tranlog table for requestId:{} ",req.requestid);
			enqTranLog.setTranType("31");
			String bankname = this.propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			enqTranLog.setMid(bankname + bankname);
			enqTranLog.setTid(bankname + bankname);
			if ("9211".equals(req.benemmid.substring(0, 4))) {
				enqTranLog.setTranInfo("P2P");
			} else {
				enqTranLog.setTranInfo("P2PO");
			}
			enqTranLog.setStan(stan);
			enqTranLog.setStatus(ReqTraceFields.PENDING);
			enqTranLog.setMspId(req.mspid);
			enqTranLog.setSource("NPCI");
			enqTranLog.setSourceIp(this.ipAddress);
			enqTranLog.setRemarks(req.remarks);
			enqTranLog.setTranChannel(req.traninitchannelname);
			enqTranLog.setRequestId(req.requestid);
			enqTranLog.setRrn(rrn);
			if (StringUtils.hasText(rc))
				enqTranLog.setAuxrc(rc);
			enqTranLog.setBeneMMID(req.benemmid);
			enqTranLog.setBeneMobileNumber(req.benemobilenumber);
			enqTranLog.setBeneName(beneName);
			enqTranLog.setRemittorAccountNumber(req.remitteraccntnum);
			enqTranLog.setRemittorMMID(req.remittermmid);
			enqTranLog.setRemittorMobileNumber(req.remittermobilenumber);
			enqTranLog.setRemittorName(req.remittername);
			enqTranLog.setRemitteracctype(ReqTraceFields.SAVINGS);
			enqTranLog.setRemmiterifsc(impsProperties.remitterIfsc());
			enqTranLog.setResponseCode(rc);
			enqTranLog.setStatus(ReqTraceFields.PENDING);
			enqTranLog.setTxnDate(new Date());
			enqTranLog.setTxnid(req.txnid);
			enqTranLog.setRemitterMcc(sp.getMcc());
			return enqTranLog;
		} catch (Exception e) {
			log.error("{}::{} Exception in saving Naming Enquiry request for requestid :{} ,details:{}",req.requestid, e);
			return null;
		}
	}

	public NameEnqTranlog updateNameEnqTranLog(RespValAddData resp, NameEnqTranlog enqTranlog) {
		try {
			log.info("{} :: {} Updating respvaladd in NameEnqTranlog ",resp.impsReqTrace.txnId,resp.impsReqTrace.apiName);
			resp.impsReqTrace.addNewEntry("UPDATING IN NAMEENQTRANLOG");
			if (ReqTraceFields.SUCCESS.equalsIgnoreCase(resp.getResp().getResult().name())) {
				enqTranlog.setResponseCode(ResultCode.APPROVED);
			} else {
				enqTranlog.setResponseCode(resp.getResp().getErrCode());
			}
			enqTranlog.setStatus(resp.getResp().getResult().name());
			if (resp.resp.getIfsc() != null)
				enqTranlog.setBeneIFSC(resp.resp.getIfsc());
			if (resp.resp.getCode() != null)
				enqTranlog.setBeneMcc(resp.resp.getCode());
			if (resp.resp.getAcNum() != null)
				enqTranlog.setBeneMobileNumber(resp.resp.getAcNum());
			if (resp.resp.getAccType() != null)
				enqTranlog.setBeneficiaryacctype(resp.resp.getAccType().name());
			if (resp.resp.getMaskName() != null)
				enqTranlog.setBeneName(resp.resp.getMaskName());
			nameEnqTranlogService.save(enqTranlog);
			return enqTranlog;
		} catch (Exception e) {
			log.error("Exception while updating respvaladd data in nameEnqtable {}", e);
			return null;
		}
	}

	public String reason(String rc) {
		String reason = null;
		olivecrypto.imps.domain.ResultCode resultCode = resultCodeService.findResultCode(rc);
		if (resultCode != null)
			reason = resultCode.getDescription();
		if (reason == null)
			if (rc.equals(ResultCode.APPROVED)) {
				reason =ReqTraceFields.SUCCESS;
			} else {
				reason =ReqTraceFields.SYSTEM_MALFUNCTION;
			}
		return reason;
	}
}
