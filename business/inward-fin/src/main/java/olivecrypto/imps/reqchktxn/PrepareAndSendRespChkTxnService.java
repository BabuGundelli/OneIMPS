package olivecrypto.imps.reqchktxn;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.common.UpdateImpsTranLog;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.TranLogAutoService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.Util;

@Service
@Slf4j
public class PrepareAndSendRespChkTxnService {

	ImpsConnector impsConnector;
	private final ImpsProperties impsProperties;
	TranLogService tranlogService;
	CreateTranLogAutoService createTranLogAutoService;
	TranLogAutoService logAutoService;
	UpdateImpsTranLog updateImpsTranLog;
	InwardUtil inwardUtil;
	
	@Value("${udirdisputediasable:true}")
	boolean udirdisputediasable;
	
	PrepareAndSendRespChkTxnService(ImpsConnector impsConnector, ImpsProperties impsProperties, UpdateImpsTranLog updateImpsTranLog,
			TranLogService tranlogService, CreateTranLogAutoService createTranLogAutoService, TranLogAutoService logAutoService,InwardUtil inwardUtil) {
		this.impsConnector = impsConnector;
		this.impsProperties = impsProperties;
		this.tranlogService = tranlogService;
		this.createTranLogAutoService = createTranLogAutoService;
		this.logAutoService = logAutoService;
		this.updateImpsTranLog = updateImpsTranLog;
		this.inwardUtil=inwardUtil;
	}

	@Async
	public void prepareRespChkTxn(ReqChkTxnData data) {
		try {
			var rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			
			if(ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(rc)) {
				log.warn("{}::{} Txn got deemed, need not to send Response back to NPCI:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,rc);
			
			} else {
				//updateImpsTranLog.updateTranlog(data.impsReqTrace, rc);
				data.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
				RespChkTxn respChkTxn = RespChkTxnBuilder.create()
						.withHead(Util.getBankMessageId(impsProperties.bankCode()), impsProperties.orgId())
						.withResp(data, rc).withTxn(data.getTxn()).build();
				data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);
				Ack ack = impsConnector.sendRespChkTxn(respChkTxn);
				if(ack != null) {
					log.info("{} ::{} Received Ack from the NPCI for RespChkTxn response", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
					data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
				}
			}
			printTraceLog(data, rc);
		} catch (MessageBuilderException e) {
			log.error("{}::{} error while sending response Details:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

	private void printTraceLog(ReqChkTxnData data, String rc) {
		data.impsReqTrace.responsecode = rc;
		data.impsReqTrace.log();
	}
	
	@Async
	public void prepareUdirRespChkTxn(ReqChkTxnData data) {
		String ifsc = data.payer.acifsc;
		try {
			UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
			var rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
			var tranlogRc = "52".equals(rc) ? "12" : rc;
			
			if (ResultCode.INVALID_MAS.equals(tranlogRc)) {
				tranlogRc = inwardUtil.m1To12RcChanges(ifsc, data.impsReqTrace, tranlogRc);
			}
			// Update tranlog status for CBS success and failure scenarios only. For timeout (RC 91), do not update the status in tranlog.
			var tranlogResult = tranlogRc == null ? null
			        : ResultCode.TIMEOUT.equals(tranlogRc) ? null
			        : ResultCode.APPROVED.equalsIgnoreCase(tranlogRc) ? ReqTraceFields.SUCCESS
			        : ResultType.FAILURE.name();
							
			if (udirdisputediasable) {
				log.info("{}::{} UDIR Response is disabled , so not sending response to NPCI ", data.getTxn().getId(),data.impsReqTrace.apiName);
				return;
			}
			createTranLogAutoService.updateUdirReqInTranLogAuto(vo, data.impsReqTrace);
			updateImpsTranLog.updateTranlog(vo, data, tranlogResult, tranlogRc);
			data.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
			RespChkTxn respChkTxn = RespChkTxnBuilder.create()
					.withHead(Util.getBankMessageId(impsProperties.bankCode()), impsProperties.orgId())
					.withUdirResp(data, rc, vo).withTxn(data.getTxn()).build();
			data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);
			Ack ack = impsConnector.sendRespChkTxn(respChkTxn);
			if (ack != null) {
				log.info("{} ::{} Received Ack from the NPCI for Udir RespChkTxn response", data.impsReqTrace.apiName,data.impsReqTrace.txnId);
				data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
			}
			printTraceLog(data, rc);
		} catch (MessageBuilderException e) {
			log.error("{}::{} error while sending response Details:{}", data.impsReqTrace.apiName,data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}
	
	@Async
	public void prepareUdirTxnDisputeRespChkTxn(ReqChkTxnData data) {
		var rc = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.RC);
		try {
			if(ResultCode.ISSUER_INOPERATIVE.equalsIgnoreCase(rc)) {
				log.warn("{}::{} Txn got deemed, need not to send Response back to NPCI:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId,rc);
			
			}
			else {
				data.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
				olivecrypto.imps.udir.RespChkTxn respChkTxn = RespChkTxnBuilderDispute.create()
						.withHead(Util.getBankMessageId(impsProperties.bankCode()), impsProperties.orgId())
						.withResp(data, rc).withTxn(data).build();
				updateAutoTranLog(data, respChkTxn);
				data.impsReqTrace.addNewEntry(IMPSReqTrace.SEND_RESPONSE);

				olivecrypto.imps.udir.Ack ack = impsConnector.send(respChkTxn);
				if (ack != null) {
					log.info("{} ::{} Received Ack from the NPCI for Udir RespChkTxn response",
							data.impsReqTrace.apiName, data.impsReqTrace.txnId);
					data.impsReqTrace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
				}
			}
			printTraceLog(data, rc);
		} catch (MessageBuilderException e) {
			log.error("{}::{} error while sending response Details:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}

	private void updateAutoTranLog(ReqChkTxnData data, olivecrypto.imps.udir.RespChkTxn respChkTxn) {
		try {
			TranLogAuto tranLogAuto = (TranLogAuto) data.impsReqTrace.contextMap.get("TRANLOG_AUTO");
			tranLogAuto.setAdjCode(respChkTxn.getResp().getRef().get(0).getAdjCode());
			tranLogAuto.setAdjFlag(respChkTxn.getResp().getRef().get(0).getAdjFlag());
			tranLogAuto.setAdjDesc(respChkTxn.getResp().getRef().get(0).getAdjRemarks());
			logAutoService.save(tranLogAuto);
		} catch (Exception e) {
			log.error("{}:: {} Exception while updating the TranLog Auto table details:{}", data.impsReqTrace.apiName, data.impsReqTrace.txnId, e);
		}
	}
}
