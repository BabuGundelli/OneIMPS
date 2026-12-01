package olivecrypto.imps.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.finservice.FinRequestService;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqChkTxn;
import olivecrypto.imps.msg.ReqPay;

@RestController
@Slf4j
@RequestMapping("/imps")
public class FinReqController extends IMPSController {

	FinRequestService finRequestService;

	FinReqController(FinRequestService finRequestService) {
		this.finRequestService = finRequestService;
	}

	@PostMapping({ "/ReqPay/{version}/urn:txnid:{txnId}" })
	public Ack reqPay(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody ReqPay req) {
		try {
			IMPSReqTrace impsReqTrace = new IMPSReqTrace(txnId, req.getTxn().getSubType().name());
			finRequestService.processReqPay(req, impsReqTrace);
		} catch (Exception e) {
			log.error("ReqPay error {}::{}", txnId, e);
		}
		return getAck(req.getHead(), "ReqPay");
	}
	
	@PostMapping({ "/ReqChkTxn/{version}/urn:txnid:{txnId}" })
	public Ack reqChkTxn(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody ReqChkTxn req){
		try {
			IMPSReqTrace impsReqTrace = new IMPSReqTrace(txnId, req.getTxn().getSubType().name());
			finRequestService.processReqChkTxn(req, impsReqTrace);
		} catch (Exception e) {
			log.error("ReqChkTxn error {}::{}", txnId, e);
		}
		return getAck(req.getHead(), "ReqChkTxn");
	}
}
