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
import olivecrypto.imps.finservice.FinRespService;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.RespPay;

@RestController
@RequestMapping(value = {"/imps"}, produces = {"application/xml"}, consumes = {"application/xml"})
public class FinRespController extends IMPSController{
	protected static final Logger log = LoggerFactory.getLogger(FinRespController.class);

	@Autowired(required = false)
	FinRespService finRespService;
	
	@PostMapping({ "/RespPay/{version}/urn:txnid:{txnId}" })
	public Ack respPay(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody RespPay resp){
		try {
			finRespService.processRespPay(resp,  new IMPSReqTrace(txnId, "RespPay"));
		} catch (Exception e) {
			log.error("RespPay error {}", txnId, e);
		}
		return getAck(resp.getHead(), "RespPay");
	}
	
	@PostMapping({ "/RespChkTxn/{version}/urn:txnid:{txnId}" })
	public Ack respPay(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody RespChkTxn resp){
		try {
			finRespService.processRespChkTxn(resp,  new IMPSReqTrace(txnId, "RespChkTxn"));
		} catch (Exception e) {
			log.error("RespChkTxn error {}", txnId, e);
		}
		return getAck(resp.getHead(), "RespChkTxn");
	}

}
