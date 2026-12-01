package olivecrypto.imps.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import jakarta.xml.bind.JAXBException;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.metaservice.MetaRespBeneDetailsService;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.RespBeneDetails;
import olivecrypto.imps.util.ReqTraceFields;

@RestController
@RequestMapping(value = "/benenamelookup", produces = MediaType.APPLICATION_XML_VALUE, consumes = MediaType.APPLICATION_XML_VALUE)
public class BeneNameLookUpRespController extends IMPSController{

	protected static final Logger log = LoggerFactory.getLogger(BeneNameLookUpRespController.class);
	
	@Autowired(required = false)
	MetaRespBeneDetailsService metaRespBeneDetailsService;
	
	@RequestMapping(method = RequestMethod.POST, value = "/RespBeneDetails/{version}/urn:txnid:{txnId}")
	public Ack respBeneDatails(@PathVariable("txnId") String txnId, @PathVariable("version")String version, @RequestBody RespBeneDetails respBeneDetails) throws JAXBException {
		try {
			metaRespBeneDetailsService.process(respBeneDetails,new IMPSReqTrace(txnId, ReqTraceFields.RESPBENEDETAILS));
		} catch (Exception e) {
			log.debug("Exception in respBeneDatails for ::{} details:{} ", txnId, e);
		}
		return getAck(respBeneDetails.getHead(),"RespBeneDetails");
	}
}
