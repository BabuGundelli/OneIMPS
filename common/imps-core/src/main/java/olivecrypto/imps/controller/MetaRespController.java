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
import olivecrypto.imps.metaservice.MetaRespService;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespHbt;
import olivecrypto.imps.msg.RespListAccPvd;
import olivecrypto.imps.msg.RespValAdd;

@RestController
@RequestMapping(value = {"/imps"}, produces = {"application/xml"}, consumes = {"application/xml"})
public class MetaRespController extends IMPSController {
	
	protected static final Logger log = LoggerFactory.getLogger(MetaRespController.class);
	@Autowired(required = false)
	MetaRespService metaRespService;

	@PostMapping({ "/RespHbt/{version}/urn:txnid:{txnId}" })
	public Ack respHbt(@PathVariable(name = "txnId") String txnId, @PathVariable(name = "version") String version, @RequestBody RespHbt resp){
		return getAck(resp.getHead(), "RespHbt");
	}

	@PostMapping({ "/RespValAdd/{version}/urn:txnid:{txnId}" })
	public Ack respValAdd(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody RespValAdd resp){
		try {
			metaRespService.processRespValAdd(resp, new IMPSReqTrace(txnId, "RespValAdd"));
		} catch (Exception e) {
			log.error("RespValAdd error {}", txnId, e);
		}
		return getAck(resp.getHead(), "RespValAdd");
	}

	@PostMapping({ "/RespListAccPvd/{version}/urn:txnid:{txnId}" })
	public Ack respListAcctPvd(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody RespListAccPvd resp){
		try {
			metaRespService.process(resp, new IMPSReqTrace(txnId, "RespListAccPvd"));
		} catch (Exception e) {
			log.error("RespListAccPvd error {}", txnId, e);
		}
		return getAck(resp.getHead(), "RespListAccPvd");
	}
}
