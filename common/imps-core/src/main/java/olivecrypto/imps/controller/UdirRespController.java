package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.finservice.UdirRespService;
import olivecrypto.imps.udir.Ack;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespComplaint;

@RestController
@RequestMapping(value = { "/udir" }, produces = { "application/xml" }, consumes = { "application/xml" })
public class UdirRespController extends IMPSController{
	protected static final Logger log = LoggerFactory.getLogger(UdirRespController.class);

	@Autowired(required = false)
	UdirRespService UdirRespService;

	@PostMapping({ "/RespComplaint/{version}/urn:txnid:{txnId}" })
	public Ack respPay(@PathVariable("txnId") String txnId, @PathVariable("version") String version,
			@RequestBody RespComplaint resp) {
		try {
			UdirRespService.processRespComplaint(resp, new IMPSReqTrace(txnId, "RespComplaint"));
		} catch (Exception e) {
			log.error("RespComplaint error {}", txnId, e);
		}
		return getAck(resp.getHead(), "RespComplaint");
	}
	
	@PostMapping({ "/RespChkTxn/{version}/urn:txnid:{txnId}" })
	public Ack respPay(@PathVariable("txnId") String txnId, @PathVariable("version") String version,@RequestBody RespChkTxn resp) {
		try {
			UdirRespService.processRespChkTxn(resp, new IMPSReqTrace(txnId, "RespChkTxn"));
		} catch (Exception e) {
			log.error("RespChkTxn error {}", txnId, e);
		}
		return getAck(resp.getHead(), "RespChkTxn");
	}

}
