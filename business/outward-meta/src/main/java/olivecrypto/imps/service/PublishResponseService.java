
package olivecrypto.imps.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.dao.service.ResultCodeService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ResultCode;
import olivecrypto.imps.meta.resp.service.ChannelConnector;
import olivecrypto.imps.p2A.P2AEnquiryRequest;
import olivecrypto.imps.p2A.P2ANamingInquiryRequest;
import olivecrypto.imps.p2A.P2AResponse;
import olivecrypto.imps.p2Fir.P2AFirEnquiryRequest;
import olivecrypto.imps.p2Fir.P2FirResponse;
import olivecrypto.imps.p2P.P2PEnquiryRequest;
import olivecrypto.imps.p2P.P2PNamingEnquiryRequest;
import olivecrypto.imps.p2P.P2PResponse;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;

@Component
public class PublishResponseService {
 private Logger log = LoggerFactory.getLogger(getClass());
  
  @Autowired
  ResultCodeService resultCodeService;
  @Autowired
  PropertyService propertyservice;
  @Autowired
  NameEnqTranlogService nameEnqTranlogService;
  @Autowired
  ChannelConnector channelConnector;
  
  
  public void successPublishP2AResponse(P2ANamingInquiryRequest req, String rc, String description) {
    String txnDate = (String)req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE); 
    String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
    String beneactype = (String)req.reqTrace.contextMap.get("BENEACTYPE");
    String beneName = (String)req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
    String ifsc = (String)req.reqTrace.contextMap.get(ReqTraceFields.IFSC);
    P2AResponse response = new P2AResponse();
    response.setRc(rc);
    log.info("P2A Success Response Description :{} for requestid:{}", description, req.requestid);
    String result=reason(rc);
    response.setResult(result);
    response.setRemitteraccno(req.remitteraccno);
    response.setRemitterIfsc(req.remitterifsc);
    response.setRemitterName(req.remittername);
    response.setRequestid(req.requestid);
    response.setTxnId(req.txnid);
    if (StringUtils.hasText(txnDate))
      response.setTxnDate(txnDate); 
    if (StringUtils.hasText(rrn))
      response.setRrn(rrn); 
    if (beneName != null) {
      response.setBeneficiaryActype(beneactype);
      response.setBeneficiaryIfsc(ifsc);
      response.setBeneficiaryName(beneName);
    } 
    channelConnector.sendP2AValAddResponse(req, response);

  }
  
  public void publishP2AResponse(String rc, String description, P2ANamingInquiryRequest req) {
    String txnDate = (String)req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
    String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
    P2AResponse response = new P2AResponse();
    response.setRc(rc);
    log.info("P2A Response Description :{} for requestid:{}", description, req.requestid);
    String result =reason(rc);
    response.setTxnId(req.txnid);
    response.setResult(result);
    response.setRequestid(req.requestid);
    if (StringUtils.hasText(txnDate))
      response.setTxnDate(txnDate); 
    if (StringUtils.hasText(rrn))
      response.setRrn(rrn); 
    channelConnector.sendP2AValAddResponse(req, response);
    
  }
  
  public void publishP2PResponse(String rc, String descrption, P2PNamingEnquiryRequest req) {
    String txnDate = (String)req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
    String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
    String beneName = (String)req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
    P2PResponse response = new P2PResponse();
    response.setTxnId(req.txnid);
    response.setResponseCode(rc);
    log.info("P2P Response Description :{} for requestid:{}", descrption, req.requestid);
    String result=reason(rc);
    response.setResult(result);
    response.setRequestId(req.requestid);
    if (StringUtils.hasText(txnDate))
      response.setTxnDate(txnDate); 
    if (StringUtils.hasText(rrn))
      response.setRrn(rrn); 
    if (StringUtils.hasText(beneName)) {
      response.setBeneName(beneName);
    } 
    channelConnector.sendP2PValAddResponse(req, response);

  }
  
  public void successPublishResponse(String rc, String description, P2PNamingEnquiryRequest req) {
    String txnDate = (String)req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
    String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
    String beneName = (String)req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
    P2PResponse response = new P2PResponse();
    response.setResponseCode(rc);
    log.info("P2P Success Response Description :{} for requestid:{}", description, req.requestid);
    String result=reason(rc);
    response.setResult(result);
    response.setTxnId(req.txnid);
    response.setRequestId(req.requestid);
    if (StringUtils.hasText(txnDate))
      response.setTxnDate(txnDate); 
    if (StringUtils.hasText(rrn))
      response.setRrn(rrn); 
    if (beneName != null) {
      response.setBeneName(beneName);
      response.setRemitterNmae(rrn);
      response.setBeneMmid(req.benemmid);
      response.setRemitterMmid(req.remittermmid);
      response.setBeneMobNum(req.benemobilenumber);
      response.setRemitterMobNum(req.remittermobilenumber);
    }
    channelConnector.sendP2PValAddResponse(req, response);
  }
  
  public void publishEnquiryResponse(String rc, P2AEnquiryRequest req) {
    String txnDate = (String)req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
    String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
    rrn = (rrn != null) ? rrn : " ";
    String beneName = (String)req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
    beneName = (beneName != null) ? beneName : " ";
    P2AResponse re = new P2AResponse();
    re.setTxnId(req.txnid);
      re.setRc(rc);
      String message = reason(rc);
      re.setResult(message);
      re.setRequestid(req.requestid);
      if (StringUtils.hasText(txnDate))
        re.setTxnDate(txnDate); 
      if (StringUtils.hasText(rrn))
        re.setRrn(rrn); 
      if (StringUtils.hasText(beneName)) {
        re.setBeneficiaryName(beneName);
      } 
		log.info("P2A Enquiry Response :{} for requestid:{}", Log.toJson(re), req.requestid);
		channelConnector.sendP2AEnquiryResponse(req, re);
		req.reqTrace.responsecode = rc;
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.reqTrace.log();
     
  }
  
	public void publishP2PEnquiryResponse(String rc, P2PEnquiryRequest req) {
		String txnDate = (String) req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
		String rrn = (String) req.reqTrace.contextMap.get(ReqTraceFields.RRN);
		rrn = (rrn != null) ? rrn : " ";
		String beneName = (String) req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
		beneName = (beneName != null) ? beneName : " ";
		P2PResponse re = new P2PResponse();
		re.setTxnId(req.txnid);
		String message = reason(rc);
		re.setResponseCode(rc);
		re.setResult(message);
		re.setRequestId(req.requestid);
		if (StringUtils.hasText(txnDate))
			re.setTxnDate(txnDate);
		if (StringUtils.hasText(rrn))
			re.setRrn(rrn);
		if (StringUtils.hasText(beneName)) {
			re.setBeneName(beneName);
		}
	    log.info("P2P Enquiry Response :{} for requestid:{}", Log.toJson(re), req.requestid);     
		channelConnector.sendP2PEnquiryResponse(req, re);
		req.reqTrace.responsecode = rc;
		req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
		req.reqTrace.log();
	}
  
  public void publishBeneLookUpResponse(String code,String result,String ackflg,BeneLookUpRequest request) {
		Result<BeneLookUpResponse> resp=new Result<BeneLookUpResponse>();
		BeneLookUpResponse re=new BeneLookUpResponse();
		re.setRequestid(request.requestid);
		re.setRespcode(code);
		re.setRespmessage(result);
		re.setTxnid(request.txnid);
		re.setAckflg(ackflg);
		resp.setData(re);
		log.info("API response sending to Channel :{}",Log.toJson(resp));
	    channelConnector.sendBeneLookUpResponse(request, re);
	}
  
  protected String reason(String rc) {
    String reason = null;
    ResultCode resultCode = resultCodeService.findResultCode(rc);
    if (resultCode != null)
      reason = resultCode.getDescription(); 
    if (reason == null)
      if (rc.equals(olivecrypto.imps.util.ResultCode.APPROVED)) {
        reason = ReqTraceFields.SUCCESS;
      } else {
        reason = ReqTraceFields.SYSTEM_MALFUNCTION;
      }  
    return reason;
  }
  
  public void publishP2AFirEnquiryResponse(String rc, P2AFirEnquiryRequest req) {
    String txnDate = (String)req.reqTrace.contextMap.get(ReqTraceFields.TXNDATE);
    String rrn = (String)req.reqTrace.contextMap.get(ReqTraceFields.RRN);
    rrn = (rrn != null) ? rrn : " ";
    String beneName = (String)req.reqTrace.contextMap.get(ReqTraceFields.BENENAME);
    beneName = (beneName != null) ? beneName : " ";
    String message = reason(rc);
    P2FirResponse response = new P2FirResponse();
    response.setTxnId(req.txnid);
    response.setRc(rc);
    response.setResult(message);
    response.setRequestid(req.requestid);
    if (StringUtils.hasText(txnDate))
      response.setTxnDate(txnDate); 
    if (StringUtils.hasText(rrn))
      response.setRrn(rrn); 
    if (StringUtils.hasText(beneName))
      response.setBeneficiaryName(beneName); 
    log.info("P2AFIR Enquiry Response :{} for requestid:{}", Log.toJson(response), req.requestid);     
    channelConnector.sendP2AFirEnquiryResponse(req, response);
    req.reqTrace.responsecode =rc;
	req.reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
	req.reqTrace.log();
  }
}
