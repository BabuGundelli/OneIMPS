package olivecrypto.imps.udir.service;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.builders.UdirReqChkTxnBuilder;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.ImpsErrorCodeService;
import olivecrypto.imps.dao.service.UdirComplaintTranlogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.service.MessageCache;
import olivecrypto.imps.service.PublishResponseService;
import olivecrypto.imps.udir.Ack;
import olivecrypto.imps.udir.ReqChkTxn;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.util.Log;

/*
 * This class is used to prepare the UDIRReqChkTxn XML Request and send it to NPCI
 */
@Service
@Slf4j
public class PrepareAndSendUdirReqChkTxn extends PublishResponseService {

	UdirComplaintTranlogService udirTranlogService;
	ImpsProperties impsProperties;
	ImpsErrorCodeService errorCodeService;
	ImpsConnector impsConnector;
	MessageCache<Object> cache;
	PropertyService propertyService;

	public PrepareAndSendUdirReqChkTxn(ImpsConnector impsConnector,
			@Nullable UdirComplaintTranlogService udirTranlogService, ImpsErrorCodeService errorCodeService,
			MessageCache<Object> cache, ImpsProperties impsProperties,PropertyService propertyService) {
		this.udirTranlogService = udirTranlogService;
		this.impsProperties = impsProperties;
		this.errorCodeService = errorCodeService;
		this.propertyService = propertyService;
		this.impsConnector = impsConnector;
		this.cache = cache;
	}

	public void prepareReqChkTxn(TranLog tranlog, ReqChkTxnStatus req, String txnId)
			throws MessageBuilderException {
		log.info("{} :: {} Preparing UDIR ReqChkTxn for NPCI", req.reqTrace.apiName, req.reqTrace.txnId);
		try {
			long cacheTimeOut = Long.valueOf(propertyService.findBySourceAndPropertyName("udir", "cache.timeout").getPropertyValue());
			ReqChkTxn reqChkTxn = new UdirReqChkTxnBuilder().create()
					.withHead(impsProperties.bankCode(), req.txnid, impsProperties.orgId())
					.withTxn(txnId, impsProperties.udirrefurl(), impsProperties.orgId(), tranlog, req.subtype)
					.build();
			req.reqTrace.addNewEntry("PREPARED_UDIRREQCHKTXN");
			req.reqTrace.addNewEntry(IMPSReqTrace.SEND_REQUEST_NPCI);
			cache.put(txnId + ":tranlog", cacheTimeOut, tranlog);
			if (!"TXNDISPUTE".equalsIgnoreCase(req.subtype)) {
				cache.put(txnId + ":txnId", cacheTimeOut, req.txnid);
			}
			Ack ack = impsConnector.send(reqChkTxn);
			if(ack!=null && StringUtils.hasText(ack.getErr()) && "200".equalsIgnoreCase(ack.getErr())) {
				log.debug("{}::{} Received ack from NPCI", req.reqTrace.txnId,req.reqTrace.apiName);
			} else {
				log.warn("{}::{} Received negative ack from NPCI:{}", req.reqTrace.txnId,req.reqTrace.apiName, Log.toJson(ack));
			}
			processTraceEnd(req.reqTrace);
		} catch (MessageBuilderException e) {
			log.error("{} :: {} Exception while Preparing UDIRReqChkTxn/connecting to NPCI details :",req.reqTrace.apiName, req.reqTrace.txnId, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		} catch (Exception e) {
			log.error("{} :: {} Exception while processing UDIRReqChkTxn/connecting to NPCI details :",req.reqTrace.apiName, req.reqTrace.txnId, e);
			req.reqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	public void processTraceEnd(IMPSReqTrace trace) {
		trace.addNewEntry(IMPSReqTrace.RECEIVED_ACK);
		trace.addNewEntry(IMPSReqTrace.PROCESS_END);
		trace.log();
	}
}
