package olivecrypto.imps.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2P.P2PCheckStatus;
import olivecrypto.imps.p2P.P2POutwardRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.P2PRequestService;
import olivecrypto.imps.util.TraceExclude;

@RestController
@Slf4j
@RequestMapping({ "/outwardFin" })
public class ImpsP2PController {

	P2PRequestService p2pRequestService;
	TraceExclude traceExclude;

	public ImpsP2PController(P2PRequestService p2pRequestService,TraceExclude traceExclude) {
		this.p2pRequestService = p2pRequestService;
		this.traceExclude = traceExclude;
	}

	@PostMapping(value = "/P2PReqPay/txnId:{txnid}")
	public DeferredResult<P2PResponse> processP2PReqPay(@RequestBody P2POutwardRequest request, @PathVariable("txnid") String txnid) {
		log.info("{}::{} Received P2POutwardRequest from channel :{}", txnid, request.reqTrace.apiName,traceExclude.toJson(request));
		IMPSReqTrace trace = new IMPSReqTrace(txnid, "P2PREQPAY"); 
		trace.contextMap = request.reqTrace.getContextMap();
		request.reqTrace = trace;
		request.reqTrace.contextMap.put("P2PREQPAY", request);
		DeferredResult<P2PResponse> dr= new DeferredResult<>(30000L, sendAPIResponse(txnid));
		p2pRequestService.processP2PReqPay(request, dr);
		return dr;
	}

	@PostMapping(value = "/P2PReqChkTxn/txnId:{txnid}")
	public DeferredResult<P2PResponse> processP2PReqCheckStatus(@RequestBody P2PCheckStatus request,@PathVariable("txnid") String txnid) {
		log.info("{}::{} Received P2PCheckStatus from channel :{}", txnid, request.reqTrace.apiName,traceExclude.toJson(request));
		IMPSReqTrace trace = new IMPSReqTrace(txnid, "P2PREQCHKTXN"); 
		trace.contextMap = request.reqTrace.getContextMap();
		request.reqTrace = trace;
		request.reqTrace.contextMap.put("P2PREQCHKTXN", request);
		DeferredResult<P2PResponse> dr= new DeferredResult<>(30000L, sendAPIResponse(txnid));
		p2pRequestService.processP2PReqChkeckStatus(request, dr);
		return dr;
	}
	
	public P2PResponse sendAPIResponse(String txnid) {
		P2PResponse response = new P2PResponse();
		response.setAck("Y");
		response.setTxnId(txnid);
		return response;
	}

}
