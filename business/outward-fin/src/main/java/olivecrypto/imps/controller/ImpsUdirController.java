package olivecrypto.imps.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.service.UdirChkStatusService;
import olivecrypto.imps.udir.RaiseComplaint;
import olivecrypto.imps.udir.ReqChkTxnStatus;
import olivecrypto.imps.udir.UdirResponse;
import olivecrypto.imps.udir.service.UdirRaiseComplaintService;
import olivecrypto.imps.util.TraceExclude;

@RestController
@Slf4j
@RequestMapping({ "/outwardudir" })
public class ImpsUdirController {

	UdirRaiseComplaintService udirRaiseComplaintService;
	UdirChkStatusService udirChkStatusService;
	TraceExclude traceExclude;
	
	public ImpsUdirController(UdirRaiseComplaintService udirRaiseComplaintService,UdirChkStatusService udirChkStatusService,TraceExclude traceExclude) {
		this.udirRaiseComplaintService=udirRaiseComplaintService;
		this.udirChkStatusService=udirChkStatusService;
		this.traceExclude=traceExclude;
	}
	
	@PostMapping("/raisecomplaint/txnId:{txnid}")
	public UdirResponse processUdirRaiseComplaintReq(@RequestBody RaiseComplaint req, @PathVariable("txnid") String txnid) {
		log.info("{}::{} Received UdirRaiseComplaintReq from channel :{}", req.reqTrace.apiName, txnid,traceExclude.toJson(req));
		IMPSReqTrace trace = new IMPSReqTrace(txnid, "RAISECOMPLAINT");
		trace.contextMap = req.reqTrace.getContextMap();
		req.reqTrace = trace;
		req.reqTrace.contextMap.put("RAISECOMPLAINT", req);
		udirRaiseComplaintService.processUdirRaiseComplaintReq(req);
		return sendAPIResponse(txnid);
	}

	@PostMapping("/checkstatus/txnId:{txnid}")
	public UdirResponse processUdirCheckStatusReq(@RequestBody ReqChkTxnStatus req,@PathVariable("txnid") String txnid) {
		log.info("{}::{} Received UdirCheckStatusReq from channel :{}",req.reqTrace.apiName, txnid,traceExclude.toJson(req));
		IMPSReqTrace trace =new IMPSReqTrace(txnid, "UDIRREQCHKTXN");
		trace.contextMap = req.reqTrace.getContextMap();
		req.reqTrace = trace;
		req.reqTrace.contextMap.put("REQCHKTXN", req);
		udirChkStatusService.processUdirReqChkTxnReq(req);
		return sendAPIResponse(txnid);
	}
	
	public UdirResponse sendAPIResponse(String txnid) {
		UdirResponse response = new UdirResponse();
		response.setAckflag("Y");
		response.setTxnid(txnid);
		return response;
	}
	
}
