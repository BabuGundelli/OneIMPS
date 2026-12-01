package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.Generated;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.NamingEnquiryService;
import olivecrypto.imps.util.Log;

@RestController
@RequestMapping({"/outwardMeta"})
public class NamingEnquiryController {
  @Generated
  private static final Logger log = LoggerFactory.getLogger(NamingEnquiryController.class);
  
  NamingEnquiryService namingInquiryService;
 
  public NamingEnquiryController(NamingEnquiryService namingInquiryService) {
	  this.namingInquiryService=namingInquiryService;
  }
  
  @PostMapping({"/P2AReqValAdd/txnId:{txnid}"})
  public P2AResponse processP2ANamingEnquiry(@RequestBody P2ANamingInquiryRequest request, @PathVariable("txnid") String txnid) {
    log.info("{} :: {} Received P2ANamingInquiryRequest from channel {}",request.reqTrace.txnId,request.reqTrace.apiName, Log.toJson(request));
    request.reqTrace = new IMPSReqTrace(txnid, "P2AReqValAdd");
    request.reqTrace.addNewEntry(IMPSReqTrace.REQ_TAKEN);
    request.reqTrace.contextMap.put("P2AREQUEST", request);
    P2AResponse p2aResponse = new P2AResponse();
    p2aResponse.setAck("Y");
    p2aResponse.setTxnId(txnid);
    namingInquiryService.processP2ANamingInquiry(request);
    return p2aResponse;
  }
  
  @PostMapping({"/P2PReqValAdd/txnId:{txnid}"})
  public P2PResponse processP2PNamingEnquiry(@RequestBody P2PNamingEnquiryRequest request, @PathVariable("txnid") String txnid) {
    log.info("{} :: {} Received P2PNamingEnquiryRequest from channel {}",request.reqTrace.txnId,request.reqTrace.apiName, Log.toJson(request));
	request.reqTrace = new IMPSReqTrace(txnid, "P2PReqValAdd");
    request.reqTrace.contextMap.put("P2PNAMINGENQUIRYREQUEST", request);
    P2PResponse p2pResponse = new P2PResponse();
    p2pResponse.setAck("Y");
    p2pResponse.setTxnId(txnid);
    namingInquiryService.processP2PNamingInquiry(request);
    return p2pResponse;
  }
  
}
