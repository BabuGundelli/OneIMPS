package olivecrypto.imps.serviceImpl;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.data.DeviceInfo;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.IdentityConstant;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.WhiteListedConstant;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.OutwardRequestService;
import olivecrypto.imps.service.ProcessPayService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ProcessPayServiceImpl extends PublishResponseService implements ProcessPayService {
	
	PropertyService propertyService;
	OutwardRequestService outwardReqService;
	private final ImpsProperties impsProperties;
	OutwardUtil outwardUtil;
	@Value("${imps.bank.cif}")
	String cif;
	
	
	public ProcessPayServiceImpl(PropertyService propertyService, ImpsProperties impsProperties,
			OutwardRequestService outwardReqService,OutwardUtil outwardUtil) {
		this.propertyService = propertyService;
		this.impsProperties = impsProperties;
		this.outwardReqService = outwardReqService;
		this.outwardUtil=outwardUtil;
	}

	@Override
	public void P2AOffUsRequest(P2AOutwardRequest req) {
		try {
			req.reqTrace.contextMap.put("TRANINFO", "P2AO");
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			ReqPayData request = new ReqPayData();
			request.impsReqTrace=req.reqTrace;
			Head head = new Head();
			head.setMsgId((String)req.reqTrace.contextMap.get("MSGID"));
			head.setOrgId(impsProperties.orgId());
			request.setHead(head);
			Txn txn = new Txn();
			txn.setId(req.txnid);
			txn.setNote(req.remarks);
			txn.setCustRef(rrn);
			txn.setRefId(stan);
			txn.setRefUrl(impsProperties.refUrl());
			txn.setTs(DateUtil.getDate().toString());
			txn.setType(PayConstant.PAY.name());
			txn.setInitiationMode(IMPSConstants.INITIATIONMODE);
			txn.setId(req.txnid);
			request.setTxn(txn);
			request.setPayer(getPayerTag(req));
			request.setPayee(getP2APayeeTag(req));
			request.setImpsReqTrace(req.reqTrace);
			outwardReqService.processRequest(request);
			return;
		} catch (Exception e) {
			log.error("{}::{} Exception While processing ReqPay Data error:{}", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}

	public Payer getPayerTag(P2AOutwardRequest req) {
		try {
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			Payer payer = new Payer();
			String acquirerId=propertyService.findBySourceAndPropertyName("imps", "acquirerid").getPropertyValue();
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String mcc= olivecrypto.imps.util.StringUtils.isBlank(sp.getMcc()) ? (String)req.reqTrace.contextMap.get("mcc") : sp.getMcc();
			payer.setAddr(acquirerId + "@" + impsProperties.bankCode().toLowerCase());
			payer.setName(req.remitterName);
			payer.setSeqNum(IMPSConstants.PAYER_SEQNUM);
			payer.setType(OutwardUtil.getEntityType(mcc).name());
			payer.setCode(mcc);
			String remiIFSC = impsProperties.remitterIfsc();
			payer.setIdentityId(req.remitterAccntNum + "|" + remiIFSC);
			payer.setIdentityType(IdentityConstant.BANK.name());
			payer.setIdentityVerifiedName(req.remitterName);
			payer.setRatingVerifiedAddress(WhiteListedConstant.TRUE.name());
			DeviceInfo device = new DeviceInfo();
			device.setMobile(req.remitterMobileNumber);
			String cifId = (String) req.reqTrace.contextMap.get("CIF_ID");
			device.setLocation((cifId != null && !cifId.isEmpty())
					? cif + outwardUtil.checkCIFID(cifId) + "IN"
					: generatingLocation(req.remitterMobileNumber));
			device.setType(req.tranInitChannelName);
			payer.mobnum = req.remitterMobileNumber.length() == 10 ? "91" + req.remitterMobileNumber
					: req.remitterMobileNumber;
			device.setCardAccTrId(impsProperties.bankCode()
					+ req.remitterMobileNumber.substring(req.remitterMobileNumber.length() - (8 - impsProperties.bankCode().length())));
			device.setCardAccIdCode(impsProperties.bankCode() + payer.mobnum);
			payer.setDevice(device);
			payer.acAddrType = AddressType.MOBILE.name();	
			payer.actype = tranlog.getRemitteracctype();
			payer.mmid = req.remitterMmid;
			return payer;
		} catch (Exception e) {
			log.error("{} :: {} Exception while preparing payer data error:{}", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
		return null;
	}

	@Override
	public void P2POffUsRequest(P2POutwardRequest req) {
		try {
			req.reqTrace.contextMap.put("TRANINFO", "P2PO");
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			ReqPayData request = new ReqPayData();
			request.impsReqTrace=req.reqTrace;
			Head head = new Head();
			head.setMsgId((String)req.reqTrace.contextMap.get("MSGID"));
			head.setOrgId(impsProperties.orgId());
			request.setHead(head);
			Txn txn = new Txn();
			txn.setId(req.txnid);
			txn.setNote(impsProperties.note() != null ? impsProperties.note() : "IMPS");
			txn.setCustRef(rrn);
			txn.setRefId(stan);
			txn.setRefUrl(impsProperties.refUrl());
			txn.setTs(DateUtil.getDate().toString());
			txn.setType(PayConstant.NAME_ENQ.name());
			txn.setInitiationMode(IMPSConstants.INITIATIONMODE);
			txn.setId(req.txnid);
			request.setTxn(txn);
			request.setPayer(getPayerTag(req));
			request.setPayee(getP2PPayeeTag(req));
			request.setImpsReqTrace(req.reqTrace);
			outwardReqService.processRequest(request);
			return;
		} catch (Exception e) {
			log.error("{}::{} Exception While preparing ReqPay Data error:{}", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
	
	@Override
	public void P2AFIRRequest(P2AOutwardRequest req) {
		try {
			req.reqTrace.contextMap.put("TRANINFO", "P2AO");
			String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
			String stan = (String) req.reqTrace.contextMap.get(ReqTraceFields.STAN);
			ReqPayData request = new ReqPayData();
			request.impsReqTrace=req.reqTrace;
			Head head = new Head();
			head.setMsgId((String)req.reqTrace.contextMap.get("MSGID"));
			head.setOrgId(impsProperties.orgId());
			request.setHead(head);
			Txn txn = new Txn();
			txn.setId(req.txnid);
			txn.setNote(impsProperties.note() != null ? impsProperties.note() : "IMPS");
			txn.setCustRef(rrn);
			txn.setRefId(stan);
			txn.setRefUrl(impsProperties.refUrl());
			txn.setTs(DateUtil.getDate().toString());
			txn.setType(PayConstant.NAME_ENQ.name());
			txn.setInitiationMode(IMPSConstants.INITIATIONMODE);
			txn.setId(req.txnid);
			request.setTxn(txn);
			request.setPayer(getPayerTag(req));
			request.setPayee(getP2APayeeTag(req));
			request.setImpsReqTrace(req.reqTrace);
			outwardReqService.processRequest(request);
			return;
		} catch (Exception e) {
			log.error("{}::{} Exception While preparing ReqPay Data error :{}", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
	}
	
	public Payer getPayerTag(P2POutwardRequest req) {
		try {
			TranLog tranlog = (TranLog) req.reqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			Payer payer = new Payer();
			String acquirerId = propertyService.findBySourceAndPropertyName("imps", "acquirerid").getPropertyValue();
			ServiceProvider sp = (ServiceProvider) req.reqTrace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			String mcc= olivecrypto.imps.util.StringUtils.isBlank(sp.getMcc()) ? (String)req.reqTrace.contextMap.get("mcc") : sp.getMcc();
			payer.setAddr(acquirerId + "@" + impsProperties.bankCode().toLowerCase());
			payer.setName(req.remitterName);
			payer.setSeqNum(IMPSConstants.PAYER_SEQNUM);
			payer.setType(OutwardUtil.getEntityType(mcc).name());
			payer.setCode(mcc);
			String remiIFSC = impsProperties.remitterIfsc();
			payer.setIdentityId(req.remitterAccntNum + "|" + remiIFSC);
			payer.setIdentityType(IdentityConstant.BANK.name());
			payer.setIdentityVerifiedName(req.remitterName);
			payer.setRatingVerifiedAddress(WhiteListedConstant.TRUE.name());
			DeviceInfo device = new DeviceInfo();
			device.setMobile(req.remitterMobileNumber);
			device.setLocation(generatingLocation(req.remitterMobileNumber));
			device.setType(req.tranInitChannelName);
			device.setCardAccTrId(impsProperties.bankCode()
					+ req.remitterMobileNumber.substring(req.remitterMobileNumber.length() - (8 - impsProperties.bankCode().length())));
			device.setCardAccIdCode(impsProperties.bankCode() + req.remitterMobileNumber);
			payer.setDevice(device);
			payer.acAddrType = AddressType.MOBILE.name();	
			payer.actype = tranlog.getRemitteracctype();
			payer.mmid = req.remitterMmid;
			payer.mobnum = req.remitterMobileNumber.length() == 10 ? "91" + req.remitterMobileNumber
					: req.remitterMobileNumber;
			return payer;
		} catch (Exception e) {
			log.error("{} :: {} Exception while preparing payer error:{}", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
		return null;
	}

	public String generatingLocation(String remitterMobileNumber) {
		String bankNamePart = impsProperties.bankCode() + " "; // Include a space after bankName
		String mobileNumberPart = "MOB"+ remitterMobileNumber.substring(remitterMobileNumber.length() - 10);
		String suffixPart = "IN";
		int fixedContentLength = bankNamePart.length() + mobileNumberPart.length() + suffixPart.length(); // 18
		int spacesToAdd = 40 - fixedContentLength; // 22 spaces
		String paddingSpaces = " ".repeat(spacesToAdd);
		String result = bankNamePart + paddingSpaces + mobileNumberPart + suffixPart;
		return result;
	}
	
	private Payee getP2PPayeeTag(P2POutwardRequest req) {
		try {
			Payee payee = new Payee();
			payee.setSeqNum(IMPSConstants.PAYEES_SEQNUM);
			payee.setCode("0000");
			payee.setType(PayerConstant.PERSON.name());
			payee.setIdentityType("");
			payee.setIdentityId(impsProperties.orgId());
			payee.setAcAddrType(AddressType.MOBILE.name());
			payee.setActype(ReqTraceFields.SAVINGS);
			payee.setMmid(req.beneMmid);
			payee.setMobileNum(req.beneMobileNumber);
			return payee;
		} catch (Exception e) {
			log.error("{}::{} Exception while preparing payee error :{} ", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
		return null;
	}
	
	private Payee getP2APayeeTag(P2AOutwardRequest req) {
		try {
			Payee payee = new Payee();
			payee.setSeqNum(IMPSConstants.PAYEES_SEQNUM);
			payee.setCode("0000");
			payee.setType(PayerConstant.PERSON.name());
			payee.setIdentityType("");
			payee.setIdentityId(impsProperties.orgId());
			payee.setAcAddrType(AddressType.ACCOUNT.name());
			payee.setActype(ReqTraceFields.SAVINGS);
			payee.setAcifsc(req.beneIfsc);
			payee.setAcnum(req.beneAccntNum);
			return payee;
		} catch (Exception e) {
			log.error("{}::{} Exception while preparing payee error:{} ", req.reqTrace.apiName, req.reqTrace.txnId,e);
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}
		return null;
	}
}
