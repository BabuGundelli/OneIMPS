package olivecrypto.imps.udir.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.builders.ReqComplaintBuilder;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.service.MessageCache;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.udir.Ack;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqComplaint;
import olivecrypto.imps.util.Log;
/*
 * This class is used to prepare the RaiseComplaint XML Request and send it to NPCI
 */
@Service
@Slf4j
public class PrepareAndSendRaiseComplaint extends PublishResponseService {

	PropertyService propertyService;
	TranLogService tranlogService;
	ImpsConnector impsConnector;
	CommonUdirService commonUdirService;
	ImpsErrorCodeService errorCodeService;
	ImpsProperties impsProperties;
	MessageCache<Object> cache;

	public PrepareAndSendRaiseComplaint(PropertyService propertyService,
			ImpsErrorCodeService errorCodeService, CommonUdirService commonUdirService, TranLogService tranlogService,
			ImpsConnector impsConnector, ImpsProperties impsProperties,MessageCache<Object> cache) {
		this.propertyService = propertyService;
		this.tranlogService = tranlogService;
		this.impsConnector = impsConnector;
		this.commonUdirService = commonUdirService;
		this.errorCodeService = errorCodeService;
		this.impsProperties = impsProperties;
		this.cache=cache;
	}
	
	public void prepareReqComplaint(RaiseComplaint req, TranLog tranlog, String txnid) throws MessageBuilderException {
		try {
			log.info("{} :: {} Preparing ReqComplaint for NPCI", txnid, req.reqTrace.apiName);
			String orgid = propertyService.findBySourceAndPropertyName("NPCI", "this.bank.acquirer.id").getPropertyValue();
			String bankName = propertyService.findBySourceAndPropertyName("NPCI", "this.bank.name.forNPCIMsg").getPropertyValue();
			long cacheTimeOut = Long.valueOf(propertyService.findBySourceAndPropertyName("udir", "cache.timeout").getPropertyValue());
			ReqComplaint reqComplaint = new ReqComplaintBuilder().create()
					.withHead(orgid,bankName)
					.withTxn(txnid, tranlog, impsProperties.udirrefurl(), req.type, orgid)
					.withComplaint(req, tranlog)
					.build();
			commonUdirService.storeComplaint(reqComplaint, tranlog.getTxnid(), req.reqTrace);
			cache.put(req.txnid,cacheTimeOut,tranlog);
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_NPCI);
			Ack ack=impsConnector.send(reqComplaint);
			if(ack!=null && StringUtils.hasText(ack.getErr()) && "200".equalsIgnoreCase(ack.getErr())) {
				log.debug("{}::{} Received ack from NPCI", req.txnid,req.reqTrace.apiName);
				tranlog.setComplaintRaised("Y");
				tranlogService.save(tranlog);
			} else {
				log.warn("{}::{} Received negative ack from NPCI:{}", req.txnid,req.reqTrace.apiName, Log.toJson(ack));
			}
			processTraceEnd(req.reqTrace);
		} catch (MessageBuilderException e) {
			log.error("{} :: {} Exception while Preparing ReqComplaint/connecting to NPCI details }",req.txnid, req.reqTrace.apiName, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		} catch (Exception e) {
			log.error("{} :: {} Exception while Processing ReqComplaint req to NPCI details :",req.txnid, req.reqTrace.apiName, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	public void processTraceEnd(IMPSReqTrace trace) {
		trace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}
}
