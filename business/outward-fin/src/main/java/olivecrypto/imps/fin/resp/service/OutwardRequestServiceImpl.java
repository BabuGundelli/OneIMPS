package olivecrypto.imps.fin.resp.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.builders.ReqPayBuilder;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqPay;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.service.CoreBankReversalService;
import olivecrypto.imps.service.OutwardRequestService;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.serviceImpl.CreateImpsTranLog;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used to prepare the REQPAY XML Request and send it to NPCI
 */
@Service
@Slf4j
public class OutwardRequestServiceImpl extends PublishResponseService implements OutwardRequestService {

	ImpsConnector impsConnector;
	CreateImpsTranLog dbService;
	ImpsErrorCodeService errorCodeService;
	CoreBankReversalService coreBankReversalService;
	TranLogService tranlogService;

	public OutwardRequestServiceImpl(TranLogService tranlogService,ImpsConnector impsConnector, CreateImpsTranLog dbService,CoreBankReversalService coreBankReversalService,
		 ImpsErrorCodeService errorCodeService) {
		this.impsConnector = impsConnector;
		this.dbService = dbService;
		this.errorCodeService = errorCodeService;
		this.coreBankReversalService=coreBankReversalService;
		this.tranlogService=tranlogService;
	}

	public void processRequest(ReqPayData data) {
		try {
			TranLog tranlog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			/*setting as 91 after receiving NPCI response we are overriding the resp rc in tranlog */
			tranlog.setResponsecode(ResultCode.TIMEOUT);
			tranlog.setSentToNpci("YES");
			tranlogService.save(tranlog);
			Ack ack = prepareReqAndSend(data);
			processAck(ack, data);
		} catch (Exception e) {
			log.error("{} :: {} Exception in process ReqPay details:{} ", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
			systemFailureResponse(data);
		}
	}

	public Ack prepareReqAndSend(ReqPayData data) throws MessageBuilderException {
		data.impsReqTrace.addNewEntry("PREPARING_REQPAY");
		log.info("{} :: {} Preparing ReqPay for NPCI", data.impsReqTrace.txnId, data.impsReqTrace.apiName);
		try {
			ReqPay reqPayData = new ReqPayBuilder().create().withHead(data.head).withTxn(data.txn, data.impsReqTrace)
					.withPayer(data.payer, data.payer.acifsc, data.impsReqTrace)
					.withPayee(data.payee, data.impsReqTrace).build();
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_NPCI);
			Ack ack = impsConnector.sendReqPay(reqPayData);
			traceProcessEnd(data);
			return ack;
		} catch (MessageBuilderException e) {
			log.error("{} :: {} Exception while Preparing ReqPay/connecting to NPCI details :{}", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
			return null;
		}
	}

	private void processAck(Ack ack, ReqPayData data) {
		TranLog tranlog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		try {
			data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			String tranInfo = (String) data.impsReqTrace.contextMap.get("TRANINFO");
			ImpsErrorCode errorCode = null;
			if ("P2AO".equalsIgnoreCase(tranInfo)) {
				P2AOutwardRequest req = (P2AOutwardRequest) (data.impsReqTrace.contextMap.get("P2AREQPAY") != null
						? data.impsReqTrace.contextMap.get("P2AREQPAY")
						: data.impsReqTrace.contextMap.get("P2AFIRREQPAY"));		
				if (ack == null) {
					log.warn("{}::{} Ack is null ",data.impsReqTrace.txnId,data.impsReqTrace.apiName);
					publishP2AResponse(ResultCode.TIMEOUT, ReqTraceFields.TIMEOUT, req);
				} else if (hasErrors(ack)) {
					errorCode = errorCodeService.findByNpciRc(ack.getErrorMessages().get(0).getErrorCd());
					log.error("{}::{} Ack received with npci errorcode:{}",  data.impsReqTrace.txnId,data.impsReqTrace.apiName,errorCode!=null?errorCode.getNpciRc():ack.getErrorMessages().get(0).getErrorCd());
					data.impsReqTrace.addNewEntry("DEBIT_REVERSAL_INITIATED");
					coreBankReversalService.processReversal(tranlog);
					publishP2AResponse(errorCode != null ? errorCode.getChannelRc() : ack.getErrorMessages().get(0).getErrorCd(),errorCode != null ? errorCode.getDescription() : ack.getErrorMessages().get(0).getErrorDtl(), req);
				}

			} else if ("P2PO".equalsIgnoreCase(tranInfo)) {
				P2POutwardRequest req = (P2POutwardRequest) data.impsReqTrace.contextMap.get("P2PREQPAY");
				if (ack == null) {
				    log.warn("{}::{} Ack is null",data.impsReqTrace.txnId,data.impsReqTrace.apiName);
					publishP2PResponse(ResultCode.TIMEOUT, ReqTraceFields.TIMEOUT, req);
				} else if (hasErrors(ack)) {
					errorCode = errorCodeService.findByNpciRc(ack.getErrorMessages().get(0).getErrorCd());
				    log.error("{}::{} Ack received with npci errorcode:{}",  data.impsReqTrace.txnId,data.impsReqTrace.apiName,errorCode!=null?errorCode.getNpciRc():ack.getErrorMessages().get(0).getErrorCd());
				    data.impsReqTrace.addNewEntry("DEBIT_REVERSAL_INITIATED");
					coreBankReversalService.processReversal(tranlog);
				    publishP2PResponse(errorCode != null ? errorCode.getChannelRc() :ack.getErrorMessages().get(0).getErrorCd(),errorCode != null ? errorCode.getDescription() : ack.getErrorMessages().get(0).getErrorDtl(), req);
				}
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing details:{} ", data.impsReqTrace.apiName,	data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	private void systemFailureResponse(ReqPayData data) {
		String tranInfo = (String) data.impsReqTrace.contextMap.get("TRANINFO");
		if ("P2AO".equalsIgnoreCase(tranInfo)) {
			P2AOutwardRequest req = (P2AOutwardRequest) (data.impsReqTrace.contextMap.get("P2AREQPAY") != null
					? data.impsReqTrace.contextMap.get("P2AREQPAY")
					: data.impsReqTrace.contextMap.get("P2AFIRREQPAY"));
			publishP2AResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		} else if ("P2PO".equalsIgnoreCase(tranInfo)) {
			P2POutwardRequest req = (P2POutwardRequest) data.impsReqTrace.contextMap.get("P2PREQPAY");
			publishP2PResponse(ResultCode.SYSTEM_MALFUNCTION, ReqTraceFields.SYSTEM_MALFUNCTION, req);
		} else {
			log.info("{}::{} traninfo not matched with P2A or P2P or Fir:{}", data.impsReqTrace.txnId,data.impsReqTrace.apiName, tranInfo);
		}
	}
	
	private boolean hasErrors(Ack ack) {
	    return ack.getErr() != null && !ack.getErr().isEmpty();
	}

	public void traceProcessEnd(ReqPayData data) {
		data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
		data.impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		data.impsReqTrace.log();
	}

}
