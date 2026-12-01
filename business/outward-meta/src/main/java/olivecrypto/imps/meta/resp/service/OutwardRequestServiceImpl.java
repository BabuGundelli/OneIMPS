package olivecrypto.imps.meta.resp.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ErrorMessage;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.LogReqServerIpAndport;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class OutwardRequestServiceImpl extends PublishResponseService implements OutwardRequestService {

	ImpsConnector impsConnector;
	NameInquiryDbService dbService;
	NameEnqTranlogService enqTranlogService;
	ImpsErrorCodeService errorCodeService;
	LogReqServerIpAndport logServerAndIp;

	public OutwardRequestServiceImpl(ImpsConnector impsConnector, NameInquiryDbService dbService,
			NameEnqTranlogService enqTranlogService, ImpsErrorCodeService errorCodeService,
			LogReqServerIpAndport logServerAndIp) {
		this.impsConnector = impsConnector;
		this.dbService = dbService;
		this.errorCodeService = errorCodeService;
		this.logServerAndIp = logServerAndIp;
		this.enqTranlogService = enqTranlogService;
	}

	public void processNamingEnquiry(ReqValAddData data) {
		try {
			log.info("{}::{} Processing ReqValaddData", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
			String tranInfo = (String) data.impsReqTrace.contextMap.get("TRANINFO");
			if ("P2AO".equalsIgnoreCase(tranInfo)) {
				P2ANamingInquiryRequest req = (P2ANamingInquiryRequest) data.impsReqTrace.contextMap.get("P2AREQUEST");
				NameEnqTranlog enqTranlog = dbService.saveinTranlog(req);
				String beneName = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME);
				enqTranlog.setBeneName(beneName);
				enqTranlog.setTranInfo(tranInfo);
				enqTranlogService.save(enqTranlog);
				Ack ack = prepareReqAndSend(data);
				processAck(ack, data);
				req.reqTrace = data.impsReqTrace;
				log.info("{}::{} received from npci for P2A reqvaladd request", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
			} else {
				P2PNamingEnquiryRequest req = (P2PNamingEnquiryRequest) data.impsReqTrace.contextMap.get("P2PNAMINGENQUIRYREQUEST");
				NameEnqTranlog enqTranlog = new NameEnqTranlog();
				enqTranlog.setTranInfo(tranInfo);
				enqTranlogService.save(dbService.saveinTranlogP2PReq(enqTranlog, req));
				Ack ack = prepareReqAndSend(data);
				processAck(ack, data);
				req.reqTrace = data.impsReqTrace;
				log.info("{}::{}  received from npci for P2A reqvaladd request", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
			}
		} catch (MessageBuilderException e) {
			log.error("{} :: {} Exception in processNamingEnquiry details:{} ", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		} catch (Exception e) {
			log.error("{} :: {} Exception in processNamingEnquiry details:{} ", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
			systemFailureResponse(data);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	private void systemFailureResponse(ReqValAddData data) {
		String tranInfo = (String) data.impsReqTrace.contextMap.get("TRANINFO");
		if ("P2AO".equalsIgnoreCase(tranInfo)) {
			P2ANamingInquiryRequest req = (P2ANamingInquiryRequest) data.impsReqTrace.contextMap.get("P2AREQUEST");
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}else if("P2PO".equalsIgnoreCase(tranInfo)) {
			P2PNamingEnquiryRequest req = (P2PNamingEnquiryRequest) data.impsReqTrace.contextMap.get("P2PNAMINGENQUIRYREQUEST");
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		}else {
			log.info("{}::{} traninfo not matched with P2A or P2P:{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, tranInfo);
		}
		
	}

	private Ack prepareReqAndSend(ReqValAddData data) throws MessageBuilderException {
		data.impsReqTrace.addNewEntry("PREPARING REQVALADD");
		log.info("{} :: {} Preparing ReqValAdd for NPCI", data.impsReqTrace.txnId, data.impsReqTrace.apiName);
		try {
			ReqValAdd reqValAddData = (new ReqValAddBuilder()).create().withHead(data.head).withTxn(data.txn)
					.withPayer(data.payer, data.payer.acifsc).withPayee(data.payee).build();
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_NPCI);
			Ack ack = impsConnector.sendReqValAdd(reqValAddData);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
			data.impsReqTrace.log();
			return ack;
		} catch (MessageBuilderException e) {
			log.error("{} :: {} Exception while Preparing ReqValAdd for NPCI details : {}  ", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
			return null;
		}
	}

	private void processAck(Ack ack, ReqValAddData data) {
		try {
			data.impsReqTrace.addNewEntry("RECEIVED ACK");
			String tranInfo = (String) data.impsReqTrace.contextMap.get("TRANINFO");
			ImpsErrorCode error = null;
			if ("P2AO".equalsIgnoreCase(tranInfo)) {
				P2ANamingInquiryRequest req = (P2ANamingInquiryRequest) data.impsReqTrace.contextMap.get("P2AREQUEST");
				req.reqTrace = data.impsReqTrace;
				if (ack == null) {
					publishP2AResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, req);
					return;
				}
				error = getErrorFromAck(ack);
				if (error != null) {
					publishP2AResponse(error.getChannelRc(), error.getDescription(), req);
					return;
				} else if (ack.getErrorMessages() != null && !ack.getErrorMessages().isEmpty()) {
					ErrorMessage errMsg = (ErrorMessage) ack.getErrorMessages().get(0);
					publishP2AResponse(errMsg.getErrorCd(), errMsg.getErrorDtl(), req);
					return;
				}
			} else if ("P2PO".equalsIgnoreCase(tranInfo)) {
				P2PNamingEnquiryRequest req = (P2PNamingEnquiryRequest) data.impsReqTrace.contextMap.get("P2PNAMINGENQUIRYREQUEST");
				req.reqTrace = data.impsReqTrace;
				if (ack == null) {
					publishP2PResponse(ResultCode.ISSUER_INOPERATIVE, ReqTraceFields.TIMEOUT, req);
					return;
				}
				error = getErrorFromAck(ack);
				if (error != null) {
					publishP2PResponse(error.getChannelRc(), error.getDescription(), req);
					return;
				} else if (ack.getErrorMessages() != null && !ack.getErrorMessages().isEmpty()) {
					ErrorMessage errMsg = (ErrorMessage) ack.getErrorMessages().get(0);
					publishP2PResponse(errMsg.getErrorCd(), errMsg.getErrorDtl(), req);
					return;
				}
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing Ack:{} details:{} ",data.impsReqTrace.apiName, data.impsReqTrace.txnId, ack, e );
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	private ImpsErrorCode getErrorFromAck(Ack ack) {
		if (ack.getErrorMessages() != null && !ack.getErrorMessages().isEmpty()) {
			ErrorMessage errMsg = (ErrorMessage) ack.getErrorMessages().get(0);
			return errorCodeService.findByNpciRc(errMsg.getErrorCd());
		}
		if (ack.getErr() != null) {
			return errorCodeService.findByNpciRc(ack.getErr());
		}
		return null;
	}
}
