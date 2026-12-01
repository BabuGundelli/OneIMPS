package olivecrypto.imps.checkstatus.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.builders.ReqCheckTxnBuilder;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.domain.ImpsErrorCode;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqChkTxn;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used to prepare the ReqChkTxn XML Request and send it to NPCI
 */
@Service
@Slf4j
public class PrepareAndSendCheckStatusReq extends PublishResponseService{

	ImpsConnector impsConnector;
	ImpsProperties impsProperties;
	ImpsErrorCodeService errorCodeService;
	
	public PrepareAndSendCheckStatusReq(ImpsConnector impsConnector, ImpsProperties impsProperties,ImpsErrorCodeService errorCodeService) {
		this.impsConnector = impsConnector;
		this.impsProperties = impsProperties;
		this.errorCodeService=errorCodeService;
	}

	public void prepareAndSendCheckStatusReq(IMPSReqTrace trace) {
		log.info("{}::{} Preparing ReqChkTxn ",trace.apiName,trace.txnId);
		TranLog tranlog=(TranLog)trace.contextMap.get(ReqTraceFields.TRANLOG);
		try {
		ReqChkTxn request = ReqCheckTxnBuilder.create()
					.withHead(impsProperties.orgId(), impsProperties.bankCode())
					.withTxn(tranlog, trace.txnId,impsProperties.refUrl())
					.withPayer(tranlog, trace.txnId,impsProperties.BeneAcquirerid(),impsProperties.remitterIfsc(),impsProperties.bankCode(),tranlog.getTrantype(),trace)
					.withPayee(tranlog)
					.build();
			trace.addNewEntry(IMPSReqTrace.SEND_REQUEST_NPCI);
			Ack ack=impsConnector.sendReqChkTxn(request);
			processAck(ack,trace);
			traceProcessEnd(trace);
		} catch (MessageBuilderException e) {
			log.error("{}::{} Exception while preparing ReqChkTxn/connecting to NPCI error:{}",trace.txnId,trace.apiName,e);;
			publishCheckResponse(ResultCode.TIMEOUT, trace);
		}
	}
	
	private void processAck(Ack ack, IMPSReqTrace trace) {
		try {
			if (ack == null) {
				log.warn("{}::{} Ack is null", trace.txnId, trace.apiName);
			} else if (hasErrors(ack)) {
				ImpsErrorCode errorCode = errorCodeService.findByNpciRc(ack.getErrorMessages().get(0).getErrorCd());
				log.error("{}::{} Ack received with npci errorcode:{}", trace.txnId, trace.apiName,errorCode != null ? errorCode.getNpciRc() : ack.getErrorMessages().get(0).getErrorCd());
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing Ack  details:{} ", trace.apiName, trace.txnId, e);
			trace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	
	private boolean hasErrors(Ack ack) {
	    return ack.getErr() != null && !ack.getErr().isEmpty();
	}
	
	public void traceProcessEnd(IMPSReqTrace trace) {
		trace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}
}
