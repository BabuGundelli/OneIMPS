package olivecrypto.imps.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.finservice.UdirRequestService;
import olivecrypto.imps.udir.Ack;
import olivecrypto.imps.udir.ReqChkTxn;
import olivecrypto.imps.udir.ReqComplaint;

@RestController
@Slf4j
public class UdirController extends IMPSController {

	UdirRequestService udirRequestService;

	UdirController(UdirRequestService udirRequestService) {
		this.udirRequestService = udirRequestService;
	}

	@PostMapping(value = "/udir/ReqComplaint/{version}/urn:txnid:{txnId}")
	public @ResponseBody Ack reqComplaint(@PathVariable String txnId, @PathVariable String version,
			@RequestBody ReqComplaint req) {
		udirRequestService.processComplaintAsBank(req);
		return getAck(req.getHead(), "ReqComplaint");
	}

	@PostMapping(value = "/udir/ReqChkTxn/{version}/urn:txnid:{txnId}")
	@ResponseBody
	public Ack reqChkTxn(@PathVariable String txnId, @PathVariable String version, @RequestBody ReqChkTxn reqChkTxn) {
		IMPSReqTrace impsReqTrace = new IMPSReqTrace(txnId, reqChkTxn.getTxn().getType());
		udirRequestService.processUdirReqChkTxn(reqChkTxn, impsReqTrace);
		return getAck(reqChkTxn.getHead(), "ReqChkTxn");
	}

}
