package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.metaservice.MetaRequestService;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.ReqHbt;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.service.HbtService;

@RestController
@RequestMapping(value = {"/imps"}, produces = {"application/xml"}, consumes = {"application/xml"})
public class MetaReqController extends IMPSController {
	
	protected static final Logger log = LoggerFactory.getLogger(MetaReqController.class);
	
	@Autowired(required = false)
	MetaRequestService reqservice;
	@Autowired
	HbtService hbtService;

	@GetMapping({ "/test" })
	public String test(HttpServletRequest req) {
		return "OLIVE IMPS Switch is ALIVE on:: " + req.getRemoteHost() + ":" + req.getLocalPort();
	}

	@PostMapping({ "/ReqValAdd/{version}/urn:txnid:{txnId}" })
	public Ack reqValAdd(@PathVariable("txnId") String txnId, @PathVariable("version") String version,
			@RequestBody ReqValAdd req) {
		try {
			IMPSReqTrace impsReqTrace = new IMPSReqTrace(txnId, PayConstant.NAME_ENQ.value());
			reqservice.reqValAdd(req, impsReqTrace);
		} catch (Exception e) {
			log.error("Exception while processing valAdd Request txnId::{} details:{}", txnId, e);
		}
		return getAck(req.getHead(), "ReqValAdd");
	}

	@PostMapping({ "/ReqHbt/{version}/urn:txnid:{txnId}" })
	public Ack reqHbt(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody ReqHbt req) {
		try {
			IMPSReqTrace impsReqTrace = new IMPSReqTrace(txnId, PayConstant.HBT.value());
			hbtService.reqHbt(req, impsReqTrace);
		} catch (Exception e) {
			log.error("Exception while processing valAdd Request txnId::{} details:{}", txnId, e);
		}
		return getAck(req.getHead(), "ReqHbt");
	}

}
