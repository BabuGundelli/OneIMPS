package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.metaservice.MetaReqBeneDetailsService;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ReqBeneDetails;

@RestController
@RequestMapping(value = "/benenamelookup", produces = MediaType.APPLICATION_XML_VALUE, consumes = MediaType.APPLICATION_XML_VALUE)
public class BeneNameLookUpReqController extends IMPSController {

	@Autowired(required = false)
	MetaReqBeneDetailsService metaReqBeneDetailsService;

	protected static final Logger log = LoggerFactory.getLogger("IMPSXML");
	
	@PostMapping(value = "/ReqBeneDetails/{version}/urn:txnid:{txnId}")
	public Ack reqBeneDetails(@PathVariable("txnId") String txnId, @PathVariable("version") String version, @RequestBody ReqBeneDetails req) {
		try {
			metaReqBeneDetailsService.process(req, new IMPSReqTrace(txnId, "ReqBeneDetails"));
		} catch (Exception e) {
			log.error("Exception while Processing ReqBeneDetails txnId : {} details : {} ", txnId, e);
		}
		return getAck(req.getHead(), "ReqBeneDetails");
	}
}
