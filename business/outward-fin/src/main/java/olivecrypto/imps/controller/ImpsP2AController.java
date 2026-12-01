package olivecrypto.imps.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2A.P2ACheckStatus;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.service.P2ARequestService;
import olivecrypto.imps.util.TraceExclude;

@RestController
@Slf4j
@RequestMapping({ "/outwardFin" })
public class ImpsP2AController {

	P2ARequestService p2aRequestService;
    TraceExclude traceExclude;


	public ImpsP2AController(P2ARequestService p2aRequestService,TraceExclude traceExclude) {
		this.p2aRequestService = p2aRequestService;
		this.traceExclude = traceExclude;
	}

	@PostMapping(value = "/P2AReqPay/txnId:{txnid}")
	public DeferredResult<P2AResponse> processReqPay(@RequestBody P2AOutwardRequest request, @PathVariable("txnid") String txnid) {
		log.info("{}::{} Received P2AOutwardRequest from channel :{}", txnid, request.reqTrace.apiName,traceExclude.toJson(request));
		IMPSReqTrace trace = new IMPSReqTrace(txnid, "P2AREQPAY");
		trace.contextMap = request.reqTrace.getContextMap();
		request.reqTrace = trace;
		request.reqTrace.contextMap.put("P2AREQPAY", request);
		DeferredResult<P2AResponse> dr= new DeferredResult<>(30000L, sendAPIResponse(txnid));
		p2aRequestService.processP2AReqPay(request, dr);
		return dr;

	}

	@PostMapping(value = "/P2AReqChkTxn/txnId:{txnid}")
	public DeferredResult<P2AResponse> processReqChkTxn(@RequestBody P2ACheckStatus request, @PathVariable("txnid") String txnid) {
		log.info("{}::{} Received P2ACheckStatus from channel :{}", txnid, request.reqTrace.apiName,traceExclude.toJson(request));
		IMPSReqTrace trace = new IMPSReqTrace(txnid, "P2AREQCHKTXN");
		trace.contextMap = request.reqTrace.getContextMap();
		request.reqTrace = trace;
		request.reqTrace.contextMap.put("P2AREQCHKTXN", request);
		DeferredResult<P2AResponse> dr= new DeferredResult<>(30000L, sendAPIResponse(txnid));
		p2aRequestService.processP2AReqChkTxn(request, dr);
		return dr;

	}
	
	public P2AResponse sendAPIResponse(String txnid) {
		P2AResponse response = new P2AResponse();
		response.setAck("Y");
		response.setTxnId(txnid);
		return response;
	}
}
