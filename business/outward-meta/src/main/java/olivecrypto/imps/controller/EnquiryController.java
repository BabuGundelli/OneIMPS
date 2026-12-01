package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.service.EnquiryService;
import olivecrypto.imps.service.P2AFirEnquiryService;
import olivecrypto.imps.util.Log;

@RestController
@RequestMapping({"/outwardMeta"})
public class EnquiryController {
	
  private  Logger log = LoggerFactory.getLogger(EnquiryController.class);
  
  EnquiryService enquiryService; 
  P2AFirEnquiryService p2AFirEnquiryService;
    
  public EnquiryController(EnquiryService enquiryService,P2AFirEnquiryService p2AFirEnquiryService) {
	  this.enquiryService=enquiryService;
	  this.p2AFirEnquiryService=p2AFirEnquiryService;
  }
 
  @PostMapping({"/P2AEnquiry/txnId:{txnId}"})
  @ResponseBody
  public P2AResponse processP2AEnquiry(@RequestBody @Valid P2AEnquiryRequest req, @PathVariable("txnId") String txnid) {
    log.info("Received P2AEnquiryRequest from channel  details:{} for requestid:{}",Log.toJson(req), req.requestid);
    req.reqTrace = new IMPSReqTrace(req.txnid, "P2AENQUIRY STATUS");
    enquiryService.processP2AEnquiry(req);
    P2AResponse p2aResponse = new P2AResponse();
    p2aResponse.setAck("Y");
    p2aResponse.setTxnId(txnid);
    return p2aResponse;
  }
  
  @PostMapping({"/P2PEnquiry/txnId:{txnId}"})
  @ResponseBody
  public P2PResponse processP2AEnquiry(@RequestBody P2PEnquiryRequest req, @PathVariable("txnId") String txnid) {
    log.info("Received P2PEnquiryRequest from channel details:{} for requestid:{}",Log.toJson(req), req.requestid);
    req.reqTrace = new IMPSReqTrace(req.txnid, "P2PENQUIRY STATUS");
    enquiryService.processP2PEnquiry(req);
    P2PResponse p2pResponse = new P2PResponse();
    p2pResponse.setAck("Y");
    p2pResponse.setTxnId(txnid);
    return p2pResponse;
  }
  
  @PostMapping({"/P2AFirEnquiry/txnId:{txnId}"})
  @ResponseBody
  public P2FirResponse processP2AFirEnquiry(@RequestBody P2AFirEnquiryRequest req, @PathVariable("txnId") String txnid) {
    log.info("Received P2AFirEnquiryRequest from channel detai request details:{} for requestid:{}", Log.toJson(req), req.requestid);
    req.reqTrace = new IMPSReqTrace(req.txnid, "P2AFIRENQUIRY STATUS");
    p2AFirEnquiryService.processP2AFirEnquiry(req);
    P2FirResponse firResponse = new P2FirResponse();
    firResponse.setResult("Y");
    firResponse.setTxnId(txnid);
    return firResponse;
  }
  
}
