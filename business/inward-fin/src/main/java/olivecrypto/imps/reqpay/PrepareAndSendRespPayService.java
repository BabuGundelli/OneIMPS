package olivecrypto.imps.reqpay;

import java.util.Optional;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.common.UpdateImpsTranLog;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.Util;

@Slf4j
@Service
public class PrepareAndSendRespPayService {

	private final ImpsProperties impsProperties;
	private ImpsConnector impsConnector;
	InwardUtil inwardUtil;
	UpdateImpsTranLog updateImpsTranLog;
	CreateTranLogAutoService tranLogAutoService;

	public PrepareAndSendRespPayService(ImpsProperties impsProperties, ImpsConnector impsConnector, CreateTranLogAutoService tranLogAutoService,
			InwardUtil inwardUtil, UpdateImpsTranLog updateImpsTranLog) {
		this.impsProperties = impsProperties;
		this.impsConnector = impsConnector;
		this.inwardUtil = inwardUtil;
		this.updateImpsTranLog = updateImpsTranLog;
		this.tranLogAutoService = tranLogAutoService;
	}

	@Async
	public void prepareRespPay(ReqPayData data){
		try {
			var rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			var respCode = "52".equals(rc) ? "12" : rc;
			var result = rc.equalsIgnoreCase("00") ? ReqTraceFields.SUCCESS
					: rc.equalsIgnoreCase("91") ? ResultType.DEEMED.name() : ResultType.FAILURE.name();
			if (ResultCode.INVALID_MAS.equals(respCode)) {
				respCode = inwardUtil.m1To12RcChanges(data.payer.acifsc, data.impsReqTrace, respCode);
			}
			updateImpsTranLog.updateTranlog(data.impsReqTrace, respCode,result);
			if (ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(respCode)) {
				log.warn("{}::{} Txn got deemed, need not to send Response back to NPCI:{}", data.impsReqTrace.apiName,
						data.impsReqTrace.txnId, respCode);
			} else {
				data.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
				RespPay respPay = RespPayCreditBuilder.create()
						.withHead(Util.getBankMessageId(impsProperties.bankCode()), impsProperties.orgId())
						.withResp(data, respCode).withTxn(data.txn, data.head.getTs()).build();
				
				data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);
				Ack ack = impsConnector.sendRespPay(respPay);
				data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
				if (ack != null)
					log.info("{} ::{} Received Ack from the NPCI for RespPay MsgId{}", data.impsReqTrace.apiName,
							data.impsReqTrace.txnId, ack.getReqMsgId());

			}
			setTraceLog(data, respCode, result);
			if (!ResultCode.TXN_SUCESS.equals(respCode)) {
				String failureMsg = Optional.ofNullable((String) data.impsReqTrace.contextMap.get("FAILUREMSG"))
						.filter(msg -> !msg.isBlank()).orElseGet(() -> Optional.ofNullable(data.impsReqTrace.failureMsg)
								.filter(msg -> !msg.isBlank()).orElse("SYSTEM_FAILURE"));
				data.impsReqTrace.logTrace(failureMsg,IMPSReqTrace.PROCESS_END);
				return;
			}
			inwardUtil.markAsyncCompleted(data.impsReqTrace);
			
		} catch (MessageBuilderException e) {
			log.error("{}::{} error while sending response Details:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
		}
	}

	private void setTraceLog(ReqPayData data, String respCode, String result) {
		data.impsReqTrace.responsecode = respCode;
		data.impsReqTrace.result = result;
	}

	@Async
	public void prepareRespPayReversal(ReqPayData data) {
		try {

			var rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			var result = rc.equalsIgnoreCase("00") ? ReqTraceFields.SUCCESS : ResultType.FAILURE.name();
			UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);

			updateImpsTranLog.updateTranlog(data, vo, rc, result);
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			if (ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(rc)) {
				log.warn("{}::{} Txn got deemed, need not to send Response back to NPCI:{}", data.impsReqTrace.apiName,
						data.impsReqTrace.txnId, rc);
			} else {
				data.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);

				RespPay respPay = RespPayCreditBuilder.create()
						.withHead(Util.getBankMessageId(impsProperties.bankCode()), impsProperties.orgId())
						.withReversalResp(data, rc).withTxn(data.txn, tranLog.getOriginalTS()).build();
				data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);
				impsConnector.sendRespPayUdir(respPay);
				log.info("{} ::{} Received Ack from the NPCI for RespPay response", data.impsReqTrace.apiName,
						data.impsReqTrace.txnId);
				data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			}
			setTraceLog(data, rc, result);
			data.impsReqTrace.log();
		} catch (MessageBuilderException e) {
			log.error("{}::{} error while sending response Details:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
		}
	}

	@Async
	public void prepareRespPayAutoReversal(ReqPayData data) {
		try {

			var rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			var result = rc.equalsIgnoreCase("00") ? ReqTraceFields.SUCCESS : ResultType.FAILURE.name();
			UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
			updateImpsTranLog.updateTranlog(data, vo, rc, result);
			tranLogAutoService.updateUdirReqInTranLogAuto(vo, data.impsReqTrace);
			TranLog tranLog = (TranLog) data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
			
			RespPay respPay = RespPayCreditBuilder.create()
					.withHead(Util.getBankMessageId(impsProperties.bankCode()), impsProperties.orgId())
					.withAutoReversalResp(data, rc, vo).withTxn(data.txn, tranLog.getOriginalTS()).build();
			
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);
			impsConnector.sendRespPayUdir(respPay);
			log.info("{} ::{} Received Ack from the NPCI for RespPay response", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			setTraceLog(data, rc, result);
			data.impsReqTrace.log();
		} catch (MessageBuilderException e) {
			log.error("{}::{} error while sending response Details:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage(),IMPSReqTrace.PROCESS_END);
		}
	}
}
