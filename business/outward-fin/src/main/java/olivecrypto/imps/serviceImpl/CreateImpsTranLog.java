package olivecrypto.imps.serviceImpl;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.dao.service.TranRequestLogService;
import olivecrypto.imps.data.RespChkTxnData;
import olivecrypto.imps.data.RespPayData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranRequestLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.Ref;
import olivecrypto.imps.msg.RefType;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSValidationException;
import olivecrypto.imps.util.M1To12CodeConversion;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.Util;
import olivecrypto.imps.util.Utils;
/*
 * this class is used to store the request details in tranLog ad RequestLog table for P2A,P2P and P2AFIR
 * And also capturing the Response details in tranlog after receiving the response from NPCI for P2A,P2P, P2AFIR and ReqChkTxn
 */
@Component
public class CreateImpsTranLog extends PublishResponseService{

	private Logger log = LoggerFactory.getLogger(getClass());

	TranRequestLogService requestLogService;
	ResultCodeService resultCodeService;
	PropertyService propertyService;
	private final ImpsProperties impsProperties;
	TranLogService tranLogService;
	M1To12CodeConversion m1to12conversion;
	OutwardUtil outwardUtil;
	ImpsErrorCodeService impsErrorCodeService;

	public CreateImpsTranLog(TranRequestLogService requestLogService,M1To12CodeConversion m1to12conversion,OutwardUtil outwardUtil,
			ResultCodeService resultCodeService, PropertyService propertyService,ImpsProperties impsProperties,TranLogService tranLogService,ImpsErrorCodeService impsErrorCodeService) {
		this.requestLogService = requestLogService;
		this.resultCodeService = resultCodeService;
		this.propertyService = propertyService;
		this.impsProperties=impsProperties;
		this.m1to12conversion=m1to12conversion;
		this.tranLogService=tranLogService;
		this.outwardUtil=outwardUtil;
		this.impsErrorCodeService=impsErrorCodeService;
	}
	
    //Storing P2A Request Details In RequestLog table
	public void saveP2AReqData(P2AOutwardRequest req) throws IMPSValidationException {
		try {
			TranRequestLog reqLog = new TranRequestLog();
			reqLog.setRequestId(req.requestId.trim());
			reqLog.setServiceProviderId(req.mobServiceProviderId.trim());
			reqLog.setBeneAccountNumber(req.beneAccntNum);
			reqLog.setBeneIFSC(req.beneIfsc);
			req.remarks = OutwardUtil.removeSpecialChar(req.remarks != null ? req.remarks : "");
			reqLog.setRemarks(OutwardUtil.getValueUpto(req.remarks, 50));
			reqLog.setRemittorAccountNumber(req.remitterAccntNum.trim());
			reqLog.setRemittorMMID(req.remitterMmid.trim());
			reqLog.setRemittorMobileNumber(req.remitterMobileNumber);
			req.remitterName = req.remitterName != null ? OutwardUtil.removeSpecialChar(OutwardUtil.getValueUpto(req.remitterName, 99)) :  "";
			reqLog.setRemittorName(req.remitterName);
			reqLog.setTxnDate(new Date());
			reqLog.setAmount(req.amount);
			requestLogService.save(reqLog);
			req.reqTrace.addNewEntry("STORING_IN_REQUESTLOG");
		}catch(Exception e) {
			log.error("{}::{} Exception while saving P2A request in requestlog details:{}",req.reqTrace.txnId,req.reqTrace.apiName,e.getMessage());
			throw new IMPSValidationException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
		}
	}
	//Storing P2A Request Details in TranLog table
	public TranLog saveinTranlog(P2AOutwardRequest req) {
		try {
			TranLog tranlog = new TranLog();
			if (tranLogService.findBytxnId(req.txnid) != null)
				 throw new IMPSException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
			
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			req.reqTrace.custRefId=rrn;
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String mcc= olivecrypto.imps.util.StringUtils.isBlank(sp.getMcc()) ? (String)req.reqTrace.contextMap.get("mcc") : sp.getMcc();
			String onUsOffUs=(String)req.reqTrace.contextMap.get("ONUSOFFUS");
			tranlog.setTrantype("48");
			tranlog.setTraninfo("ONUS".equals(onUsOffUs) ? "P2A" : "P2AO");
			String bankname = propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			tranlog.setMid(bankname + req.remitterMobileNumber.substring(2));
			tranlog.setTid(bankname	+ req.remitterMobileNumber.substring(req.remitterMobileNumber.length() - (8 - bankname.length())));
			tranlog.setStan(stan);
			tranlog.setStatus(ReqTraceFields.PENDING);
			tranlog.setMspId(req.mobServiceProviderId);
			tranlog.setSource("HUBAPI");
			tranlog.setSourceIp(outwardUtil.getServerIpPort());
			tranlog.setRemarks(req.remarks);
			tranlog.setTranChannel(req.tranInitChannelName);
			tranlog.setRequestid(req.requestId);
			tranlog.setRrn(rrn);
			tranlog.setBeneaccountnumber(req.beneAccntNum);
			tranlog.setBeneifsc(req.beneIfsc);
			tranlog.setBenename(req.beneName);
			tranlog.setRemittoraccountnumber(req.remitterAccntNum);
			tranlog.setRemittormmid(req.remitterMmid);
			tranlog.setRemittorMobileNumber(req.remitterMobileNumber);
			tranlog.setRemittorname(req.remitterName);
			tranlog.setRemmiterifsc(impsProperties.remitterIfsc());
			tranlog.setRemitteracctype(ReqTraceFields.SAVINGS);
			tranlog.setDebitaccountnumber(req.remitterAccntNum);
			tranlog.setCreditaccountnumber(req.beneAccntNum);
			tranlog.setTxndate(new Date());
			tranlog.setTxnid(req.reqTrace.txnId);
			tranlog.setMcc(mcc);
			tranlog.setAcquirerId(impsProperties.orgId());
			tranlog.setOriginalTS(DateUtil.getDate(new Date()).toString());
			String msgId=Util.getBankMessageId(impsProperties.bankCode());
			req.reqTrace.contextMap.put("MSGID", msgId);
			tranlog.setMsgId(msgId);
			tranlog.setInitiationMode("P2AFIRREQPAY".equals(req.reqTrace.apiName)?"12":MessageUtil.TXN_INITIATIONMODE);
			tranlog.setPurpose(MessageUtil.TXN_PURPOSE);
			String lob =(String) req.reqTrace.contextMap.get("LOB");
		    if(lob!=null) {
		    	tranlog.setLob(lob);   
		    }
		    String amountPaisa=(String)req.reqTrace.contextMap.get(ReqTraceFields.TXNAMOUNT);
			tranlog.setAmount(Integer.parseInt(amountPaisa));	
			tranlog.setCbsMuxName(StringUtils.hasText(sp.getTargetMux()) ? sp.getTargetMux() : "");
			tranlog.setAuthcode(stan);
			LocalDateTime now = LocalDateTime.now();
			LocalDateTime midnight = now.toLocalDate().plusDays(1).atStartOfDay();
			LocalDateTime from = midnight.minusMinutes(30);
			if (now.isAfter(from) && now.isBefore(midnight)) {
				tranlog.setSettlementdate(Date.from(now.plusDays(1).atZone(ZoneId.systemDefault()).toInstant()));
			} else {
				tranlog.setSettlementdate(new Date());
			}
			tranlog.setRefCategory(MessageUtil.TXN_REFCATEGORY);
			req.reqTrace.addNewEntry("STORING_IN_TRANLOG");
			return tranlog;
		} catch (Exception e) {
			log.error("{}::{} Exception while saving ReqPay in tranlog details:{}",req.reqTrace.txnId,req.reqTrace.apiName,e);
			return null;
		}
	}
	
	//Storing P2P Request Details in RequestLog table
	public void saveP2PReqData(P2POutwardRequest req) throws IMPSValidationException {
		try {
			TranRequestLog reqLog = new TranRequestLog();
			reqLog.setRequestId(req.requestId.trim());
			reqLog.setServiceProviderId(req.mobServiceProviderId.trim());
			req.remarks = OutwardUtil.removeSpecialChar(req.remarks != null ? req.remarks : "");
			reqLog.setRemarks(OutwardUtil.getValueUpto(req.remarks, 50));
			reqLog.setRemittorAccountNumber(req.remitterAccntNum);
			reqLog.setRemittorMMID(req.remitterMmid.trim());
			reqLog.setRemittorMobileNumber(req.remitterMobileNumber);
			req.remitterName = req.remitterName != null ? OutwardUtil.removeSpecialChar(OutwardUtil.getValueUpto(req.remitterName, 99)) :  "";
			reqLog.setRemittorName(req.remitterName);
			reqLog.setBeneMobileNumber(req.beneMobileNumber);
			reqLog.setBeneMMID(req.beneMmid);
			reqLog.setTxnDate(new Date());
			reqLog.setAmount(req.amount);
			requestLogService.save(reqLog);
			req.reqTrace.addNewEntry("STORING_IN_REQUESTLOG");
		} catch (Exception e) {
			log.error("{}::{} Exception while saving P2P request in requestlog details:{}", req.reqTrace.txnId,
					req.reqTrace.apiName, e.getMessage());
			throw new IMPSValidationException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
		}
	}
   //Storing FIR Object in RequestLog table
	public void saveP2AFirReqData(P2AOutwardRequest req) throws IMPSValidationException {
		try {
			TranRequestLog reqLog = new TranRequestLog();
			reqLog.setRequestId(req.requestId.trim());
			reqLog.setServiceProviderId(req.mobServiceProviderId.trim());
			reqLog.setBeneAccountNumber(req.beneAccntNum);
			reqLog.setBeneIFSC(req.beneIfsc);
			req.remarks = OutwardUtil.removeSpecialChar(req.remarks != null ? req.remarks : "");
			reqLog.setRemarks(OutwardUtil.getValueUpto(req.remarks, 50));
			reqLog.setRemittorAccountNumber(req.remitterAccntNum);
			reqLog.setRemittorMMID(req.remitterMmid.trim());
			reqLog.setRemittorMobileNumber(req.remitterMobileNumber != null && req.remitterMobileNumber.length() == 10
					? "91" + req.remitterMobileNumber
					: req.remitterMobileNumber);
			req.remitterName = req.remitterName != null ? OutwardUtil.removeSpecialChar(OutwardUtil.getValueUpto(req.remitterName, 99)) : "";
			reqLog.setRemittorName(req.remitterName);
			reqLog.setTxnDate(new Date());
			reqLog.setAmount(req.amount);
			requestLogService.save(reqLog);
			req.reqTrace.addNewEntry("STORING_IN_REQUESTLOG");
		} catch (Exception e) {
			log.error("{}::{} Exception while saving P2AFIR request in requestlog details:{}", req.reqTrace.txnId,
					req.reqTrace.apiName, e.getMessage());
			throw new IMPSValidationException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
		}
	}
	//Storing P2P Request  Details in tranlog table
	public TranLog saveinTranlogP2PReq(P2POutwardRequest req) {
		try {
			TranLog tranlog = new TranLog();
			if (tranLogService.findBytxnId(req.txnid) != null)
				 throw new IMPSException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
			
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			req.reqTrace.custRefId=rrn;
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String mcc= olivecrypto.imps.util.StringUtils.isBlank(sp.getMcc()) ? (String)req.reqTrace.contextMap.get("mcc") : sp.getMcc();
			tranlog.setTrantype("45");
			String onUsOffUs=(String)req.reqTrace.contextMap.get("ONUSOFFUS");
			tranlog.setTraninfo("ONUS".equals(onUsOffUs) ? "P2P" : "P2PO");
			String bankname = propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			tranlog.setMid(bankname + req.remitterMobileNumber.substring(2));
			tranlog.setTid(bankname	+ req.remitterMobileNumber.substring(req.remitterMobileNumber.length() - (8 - bankname.length())));
			tranlog.setStan(stan);
			tranlog.setStatus(ReqTraceFields.PENDING);
			tranlog.setMspId(req.mobServiceProviderId);
			tranlog.setSource("HUBAPI");
			tranlog.setSourceIp(outwardUtil.getServerIpPort());
			tranlog.setRemarks(req.remarks);
			tranlog.setTranChannel(req.tranInitChannelName);
			tranlog.setRequestid(req.requestId);
			tranlog.setRrn(rrn);
			tranlog.setBeneMobileNumber(req.beneMobileNumber != null && req.beneMobileNumber.length() == 10
					? "91" + req.beneMobileNumber : req.beneMobileNumber);
			tranlog.setBenemmid(req.beneMmid);
			tranlog.setBenename(req.beneName);
			tranlog.setRemittoraccountnumber(req.remitterAccntNum);
			tranlog.setRemittormmid(req.remitterMmid);
			tranlog.setRemittorMobileNumber(req.remitterMobileNumber);
			tranlog.setRemittorname(req.remitterName);
			tranlog.setRemmiterifsc(impsProperties.remitterIfsc());
			tranlog.setRemitteracctype(ReqTraceFields.SAVINGS);
			tranlog.setTxndate(new Date());
			tranlog.setTxnid(req.reqTrace.txnId);
			tranlog.setMcc(mcc);
			tranlog.setAcquirerId(impsProperties.orgId());
			tranlog.setOriginalTS(DateUtil.getDate(new Date()).toString());
			String msgId=Util.getBankMessageId(impsProperties.bankCode());
			req.reqTrace.contextMap.put("MSGID", msgId);
			tranlog.setMsgId(msgId);
			tranlog.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
			tranlog.setPurpose(MessageUtil.TXN_PURPOSE);
			String amountPaisa=(String)req.reqTrace.contextMap.get(ReqTraceFields.TXNAMOUNT);
			tranlog.setAmount(Integer.parseInt(amountPaisa));			
			tranlog.setCbsMuxName(StringUtils.hasText(sp.getTargetMux()) ? sp.getTargetMux() : "");
			tranlog.setAuthcode(stan);
			LocalDateTime now = LocalDateTime.now();
			LocalDateTime midnight = now.toLocalDate().plusDays(1).atStartOfDay();
			LocalDateTime from = midnight.minusMinutes(30);
			if (now.isAfter(from) && now.isBefore(midnight)) {
				tranlog.setSettlementdate(Date.from(now.plusDays(1).atZone(ZoneId.systemDefault()).toInstant()));
			} else {
				tranlog.setSettlementdate(new Date());
			}
			tranlog.setRefCategory(MessageUtil.TXN_REFCATEGORY);
			req.reqTrace.addNewEntry("STORING_IN_TRANLOG");
			return tranlog;
		} catch (Exception e) {
			log.error("{}::{}Exception while saving ReqPay request in tranlog details:{}",req.reqTrace.txnId,req.reqTrace.apiName,e);
			return null;
		}
	}
	//updating RespPay received from NPCI
	public TranLog updateTranLog(RespPayData resp, TranLog tranlog) {
	    try {
	        Ref ref = Utils.getRef(resp.getRespPay().getResp().getRef(), RefType.PAYEE);
	        resp.impsReqTrace.contextMap.put("AUTHCODE", ref.getApprovalNum());
	        resp.impsReqTrace.contextMap.put(ReqTraceFields.BENENAME, ref.getRegName());
	        String respCode = Optional.ofNullable(ref.getRespCode()).orElse("");
	        
			if (ReqTraceFields.FAILURE.equals(resp.getResp().getResult())) {
				String errCode = resp.getResp().getErrorCode();
				// Handle M1 to 12 conversion
				ImpsErrorCode channelRc;
				if ("M1".equalsIgnoreCase(errCode)) {
					respCode = m1to12conversion.m1To12RcChanges(tranlog.getRemmiterifsc(), resp.impsReqTrace, errCode);
					channelRc = impsErrorCodeService.findByNpciRc(respCode);
				}
				// Handle U31
				else if ("U31".equalsIgnoreCase(errCode)) {
					respCode = ref.getRespCode();
					channelRc = impsErrorCodeService.findByNpciRc(respCode);
				} else {
					channelRc = impsErrorCodeService.findByNpciRc(errCode);
					respCode = (channelRc != null && channelRc.getChannelRc() != null) ? channelRc.getChannelRc(): ResultCode.INVALID_TRANSACTION;
				}
				tranlog.setFailureReason(channelRc != null ? channelRc.getDescription() : "INVALID TRANSACTION");
				tranlog.setFailurecode(respCode);
			}
	        resp.impsReqTrace.contextMap.put(ReqTraceFields.RC, respCode);
	        resp.impsReqTrace.contextMap.put(ReqTraceFields.BENEFICIARYACCTYPE, ref.getAccType());
	        if (StringUtils.hasText(respCode))
	            tranlog.setResponsecode(respCode);

	        if (StringUtils.hasText(resp.getResp().getResult()))
	            tranlog.setStatus(resp.getResp().getResult());

	        if (StringUtils.hasText(ref.getRegName())) {
	            String benename = ref.getRegName().trim();
	            tranlog.setBenename(OutwardUtil.getValueUpto(benename, 99));
	        }

	        resp.impsReqTrace.addNewEntry("UPDATING_IN_TRANLOG");
	        return tranlog;
	    } catch (Exception e) {
	        log.error("{} :: {} Exception while updating respPay in tranlog", resp.impsReqTrace.txnId, resp.impsReqTrace.apiName, e);
	        return null;
	    }
	}
	
	//updating RespChkTxn received from NPCI
	public TranLog updateTranLog(RespChkTxnData resp,TranLog tranlog) {
		String rc=null;
		try {
			if (ReqTraceFields.SUCCESS.equals(resp.getResp().getResult())) {
				rc=ResultCode.APPROVED;
				setReconstatus(tranlog, rc,"TRANSACTION APPROVED");
			} else if(ReqTraceFields.FAILURE.equals(resp.getResp().getResult())) {
				String errCode = resp.getResp().getErrorCode();
				String channelRc = errCode;
				if ("U31".equalsIgnoreCase(errCode)) {
					Ref ref = Utils.getRef(resp.getResponse().getResp().getRef(), RefType.PAYEE);
		            channelRc = ref != null ? ref.getRespCode() : "";
				} else {
					ImpsErrorCode errorCode = impsErrorCodeService.findByNpciRc(errCode);
					channelRc =errorCode!=null?errorCode.getChannelRc():errCode;
				}
				rc=channelRc;
				if(ResultCode.ORIGINALTXN_FAILED.equals(rc)) {
					setReconstatus(tranlog, rc,"VERIFICATION SUCCESSFUL ORGINAL TRXN DECLINED");
				}

			}
			else {
				rc =ResultCode.TIMEOUT;
				log.info("{} :: {} Transaction is in pending state as response code is {}", resp.impsReqTrace.txnId,resp.impsReqTrace.apiName,rc);
			}
			resp.impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
			resp.impsReqTrace.addNewEntry("UPDATING_IN_TRANLOG");
			return tranlog;
		} catch (Exception e) {
			log.error("{} :: {} Exception while updating respChkTxn in tranlog error :{}",resp.impsReqTrace.txnId,resp.impsReqTrace.apiName, e);
			return null;
		}
	}

	public void setReconstatus(TranLog tranlog, String rc ,String desc) {
		tranlog.setReconResponseDate(new Date());
		tranlog.setReconResponseMessage(desc);
		tranlog.setReconResponseCode(rc);
	}

	//Storing FIR Details in tranlog table
	public TranLog saveinTranlogFir(P2AOutwardRequest req) {
		try {
			TranLog tranlog = new TranLog();
			if (tranLogService.findBytxnId(req.txnid) != null)
				 throw new IMPSException(ResultCode.DUPLICATE_TXN,ReqTraceFields.DUPLICATE_TXN);
			
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			tranlog.setTrantype("48");
			tranlog.setTraninfo("P2AO");
			String bankname = propertyService.findBySourceAndPropertyName("imps", "bankname").getPropertyValue();
			tranlog.setMid(bankname + req.remitterMobileNumber.substring(2));
			tranlog.setTid(bankname	+ req.remitterMobileNumber.substring(req.remitterMobileNumber.length() - (8 - bankname.length())));
			tranlog.setStan(stan);
			tranlog.setStatus(ReqTraceFields.PENDING);
			tranlog.setMspId(req.mobServiceProviderId);
			tranlog.setSource("HUBAPI");
			tranlog.setSourceIp(outwardUtil.getServerIpPort());
			tranlog.setRemarks(req.remarks);
			tranlog.setTranChannel(req.tranInitChannelName);
			tranlog.setRequestid(req.requestId);
			tranlog.setRrn(rrn);
			tranlog.setBeneaccountnumber(req.beneAccntNum);
			tranlog.setBeneifsc(req.beneIfsc);
			tranlog.setBenename(req.fir.beneficiaryCustomerName);
			tranlog.setRemittoraccountnumber(req.remitterAccntNum);
			tranlog.setRemittormmid(req.remitterMmid);
			tranlog.setRemittorMobileNumber(req.remitterMobileNumber != null && req.remitterMobileNumber.length() == 10 ? "91" + req.remitterMobileNumber : req.remitterMobileNumber);
			tranlog.setRemittorname(req.remitterName);
			tranlog.setRemmiterifsc(impsProperties.remitterIfsc());
			tranlog.setRemitteracctype(ReqTraceFields.SAVINGS);
			tranlog.setTxndate(new Date());
			tranlog.setTxnid(req.reqTrace.txnId);
			tranlog.setMcc(sp.getMcc());
			tranlog.setAcquirerId(impsProperties.orgId());
			tranlog.setOriginatorId(req.fir.originatorId);
			tranlog.setPurpose(req.fir.purposeCode);
			tranlog.setOriginalTS(DateUtil.getDate(new Date()).toString());
			String msgId=Util.getBankMessageId(impsProperties.bankCode());
			req.reqTrace.contextMap.put("MSGID", msgId);
			tranlog.setMsgId(msgId);
			tranlog.setInitiationMode("12");
			tranlog.setPurpose(MessageUtil.TXN_PURPOSE);
			req.reqTrace.contextMap.put(ReqTraceFields.ORIGINATORID, req.fir.originatorId);
			req.reqTrace.contextMap.put(ReqTraceFields.PURPOSECODE, req.fir.purposeCode);
			String amountPaisa=(String)req.reqTrace.contextMap.get(ReqTraceFields.TXNAMOUNT);
			tranlog.setAmount(Integer.parseInt(amountPaisa));	
			tranlog.setCbsMuxName(StringUtils.hasText(sp.getTargetMux()) ? sp.getTargetMux() : "");
			tranlog.setAuthcode(stan);
			LocalDateTime now = LocalDateTime.now();
			LocalDateTime midnight = now.toLocalDate().plusDays(1).atStartOfDay();
			LocalDateTime from = midnight.minusMinutes(30);
			if (now.isAfter(from) && now.isBefore(midnight)) {
				tranlog.setSettlementdate(Date.from(now.plusDays(1).atZone(ZoneId.systemDefault()).toInstant()));
			} else {
				tranlog.setSettlementdate(new Date());
			}
			tranlog.setRefCategory(MessageUtil.TXN_REFCATEGORY);
			req.reqTrace.addNewEntry("STORING_IN_TRANLOG");
			return tranlog;
		} catch (Exception e) {
			log.error("{}:{} Exception while saving ReqPay in tranlog details:{}",req.reqTrace.txnId,req.reqTrace.apiName,e);
			return null;
		}
	}
	//Genarating new RequestLog object
	public void generateRequestLog(String mspId, String requestid, String remittermmid, String remittermobilenumber,IMPSReqTrace trace) {
		try {
			TranRequestLog tr = new TranRequestLog();
			tr.setRequestId(requestid);
			tr.setServiceProviderId(mspId);
			tr.setRemittorMobileNumber(remittermobilenumber);
			tr.setRemittorMMID(remittermmid);
			tr.setTxnDate(new Date());
			tr.setStatus(ResultCode.NOREQUESTAVAILABLE);
			requestLogService.save(tr);
			trace.addNewEntry("STORING_IN_REQUESTLOG");
		} catch (Exception e) {
			log.error("{}::{} Exception while logging outward checkstatus req  in RequestLog details:{}",trace.txnId,trace.apiName,e);
		}
	}
	
}
