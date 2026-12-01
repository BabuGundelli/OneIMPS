package olivecrypto.imps.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.P2AFirRequestService;
import olivecrypto.imps.util.TraceExclude;

@RestController
@Slf4j
@RequestMapping({ "/outwardFin" })
public class ImpsP2AFirController {

	P2AFirRequestService p2aFirRequestService;
    TraceExclude traceExclude;

	public ImpsP2AFirController(P2AFirRequestService p2aFirRequestService,TraceExclude traceExclude) {
		this.p2aFirRequestService = p2aFirRequestService;
		this.traceExclude = traceExclude;
	}

	@PostMapping(value = "/P2AFirReqPay/txnId:{txnid}")
	public DeferredResult<P2FirResponse> processFirReqPay(@RequestBody P2AOutwardRequest request, @PathVariable("txnid") String txnid) {
		log.info("{}::{} Received FIROutwardRequest from channel :{}", txnid, request.reqTrace.apiName,traceExclude.toJson(request));
		IMPSReqTrace trace = new IMPSReqTrace(txnid, "P2AFIRREQPAY");
		trace.contextMap = request.reqTrace.getContextMap();
		request.reqTrace = trace;
        request.reqTrace.contextMap.put("P2AFIRREQPAY", request);
		DeferredResult<P2FirResponse> dr= new DeferredResult<>(30000L, getDefaultResponse(txnid));
        p2aFirRequestService.processP2AFirReqPay(request, dr);
        return dr;
	}

	private P2FirResponse getDefaultResponse(String txnid) {
		P2FirResponse resp=new P2FirResponse();
        resp.setResult("Y");
        resp.setTxnId(txnid);
		return resp;
	}
}
