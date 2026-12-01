package olivecrypto.imps.connector;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.Ref;
import olivecrypto.imps.msg.RefType;
import olivecrypto.imps.msg.ReqBeneDetails;
import olivecrypto.imps.msg.ReqChkTxn;
import olivecrypto.imps.msg.ReqHbt;
import olivecrypto.imps.msg.ReqListAccPvd;
import olivecrypto.imps.msg.ReqPay;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.msg.RespBeneDetails;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.RespHbt;
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.msg.RespValAdd;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.Utils;

@Configuration
public class ImpsConnector {

    protected static final Logger log = LoggerFactory.getLogger(ImpsConnector.class);
    protected static final Logger impsxml = LoggerFactory.getLogger("IMPSXML");

    @Autowired
    WebClient xmlWebClient;
    
    @Autowired
    @Qualifier("xmlRestTemplate")
    RestTemplate restTemplate;
    
    @Value("${imps.resttemplate.enabled}")
    String restTemplateEnabled;

    private final ImpsProperties impsProperties;
	public ImpsConnector(ImpsProperties impsProperties) {
	    this.impsProperties = impsProperties;
	}
    public Ack sendReqHbt(ReqHbt reqHbt) {
        String uri = impsProperties.npciUrl() + "/ReqHbt/" + reqHbt.getHead().getVer() + "/urn:txnid:" + reqHbt.getTxn().getId();
        return postRequest(uri, reqHbt);
    }

    public Ack sendReqListAccPvd(ReqListAccPvd reqList) {
        String uri = impsProperties.npciUrl() + "/ReqListAccPvd/" + reqList.getHead().getVer() + "/urn:txnid:" + reqList.getTxn().getId();
        return postRequest(uri, reqList);
    }

    public Ack sendReqPay(ReqPay reqPay) {
        String uri = impsProperties.npciUrl() + "/ReqPay/" + reqPay.getHead().getVer() + "/urn:txnid:" + reqPay.getTxn().getId();
        return postRequest(uri, reqPay);
    }

    public Ack sendRespPay(RespPay respPay) {
        String uri = impsProperties.npciUrl() + "/RespPay/" + respPay.getHead().getVer() + "/urn:txnid:" + respPay.getTxn().getId();
        Ref ref = Utils.getRef(respPay.getResp().getRef(), RefType.PAYEE);
        if ("91".equals(respPay.getResp().getErrCode()) || "91".equals(ref.getRespCode())
                || (ResultType.DEEMED == respPay.getResp().getResult())) {
            return null;
        }
        return postRequest(uri, respPay);
    }

    public Ack sendRespPayUdir(RespPay respPay) {
        String uri = impsProperties.npciUrl() + "/RespPay/" + respPay.getHead().getVer() + "/urn:txnid:" + respPay.getTxn().getId();
        return postRequest(uri, respPay);
    }
    
    public Ack sendRespHbt(RespHbt respHbt) {
        String uri = impsProperties.npciUrl() + "/RespHbt/" + respHbt.getHead().getVer() + "/urn:txnid:" + respHbt.getTxn().getId();
        return postRequest(uri, respHbt);
    }

    public Ack sendReqChkTxn(ReqChkTxn reqChkTxn) {
        String uri = impsProperties.npciUrl() + "/ReqChkTxn/" + reqChkTxn.getHead().getVer() + "/urn:txnid:" + reqChkTxn.getTxn().getId();
        return postRequest(uri, reqChkTxn);
    }

    public Ack sendRespChkTxn(RespChkTxn respChkTxn) {
        String uri = impsProperties.npciUrl() + "/RespChkTxn/" + respChkTxn.getHead().getVer() + "/urn:txnid:" + respChkTxn.getTxn().getId();
        Ref ref = Utils.getRef(respChkTxn.getResp().getRef(), RefType.PAYEE);
        if ("91".equals(respChkTxn.getResp().getErrCode()) || "91".equals(ref.getRespCode())
                || ("DEEMED".equals(respChkTxn.getResp().getResult()))) {
            return null;
        }
        return postRequest(uri, respChkTxn);
    }

    public Ack sendReqValAdd(ReqValAdd reqValAdd) {
        String uri = impsProperties.npciUrl() + "/ReqValAdd/" + reqValAdd.getHead().getVer() + "/urn:txnid:" + reqValAdd.getTxn().getId();
        return postRequest(uri, reqValAdd);
    }

    public Ack sendRespValAdd(RespValAdd respValAdd) {
        String uri = impsProperties.npciUrl() + "/RespValAdd/" + respValAdd.getHead().getVer() + "/urn:txnid:" + respValAdd.getTxn().getId();
        return postRequest(uri, respValAdd);
    }

    public Ack send(ReqBeneDetails reqBene) {
        String uri = impsProperties.beneNpciUrl() + "/ReqBeneDetails/" + reqBene.getHead().getVer() + "/urn:txnid:" + reqBene.getTxn().getId();
        return postRequest(uri, reqBene);
    }

    public Ack send(RespBeneDetails resp) {
        String uri = impsProperties.beneNpciUrl() + "/RespBeneDetails/" + resp.getHead().getVer() + "/urn:txnid:" + resp.getTxn().getId();
        return postRequest(uri, resp);
    }
    
    public olivecrypto.imps.udir.Ack send(olivecrypto.imps.udir.RespChkTxn chkTxn){
    	String uri = impsProperties.udirUrl()+ "/RespChkTxn/" + "1.0" + "/urn:txnid:" + chkTxn.getTxn().getId();
    	return postUdirRequest(uri, chkTxn);
    }
    
    public olivecrypto.imps.udir.Ack send(olivecrypto.imps.udir.ReqChkTxn chkTxn){
    	String uri = impsProperties.udirUrl()+ "/ReqChkTxn/" + "1.0" + "/urn:txnid:" + chkTxn.getTxn().getId();
    	return postUdirRequest(uri, chkTxn);
    }
    public olivecrypto.imps.udir.Ack send(olivecrypto.imps.udir.ReqComplaint complaint){
    	String uri = impsProperties.udirUrl()+ "/ReqComplaint/" + "1.0" + "/urn:txnid:" + complaint.getTxn().getId();
    	return postUdirRequest(uri, complaint);
    }
    
    public olivecrypto.imps.udir.Ack send(olivecrypto.imps.udir.RespComplaint complaint){
    	String uri = impsProperties.udirUrl()+ "/RespComplaint/" + "1.0" + "/urn:txnid:" + complaint.getTxn().getId();
    	return postUdirRequest(uri, complaint);
    }

    private <T> Ack postRequest(String uri, T requestObj) {
        try {
        	if("true".equalsIgnoreCase(restTemplateEnabled)) {
        		Ack ack = restTemplate.postForObject(uri, requestObj, Ack.class);
				if (ack != null) {
					impsxml.info("Ack received from npci::{} ", Log.toJson(ack));
				}
				return ack;
        	}
        	
        	
            Ack ack = xmlWebClient.post()
                    .uri(uri)
                    .contentType(MediaType.APPLICATION_XML)
                    .accept(MediaType.APPLICATION_XML)
                    .body(BodyInserters.fromValue(requestObj))
                    .retrieve()
                    .bodyToMono(Ack.class)
                    .block();

            if (ack != null) {
                impsxml.info("Ack received from npci::{} ", Log.toJson(ack));
            }
            return ack;
        } catch (Exception e) {
            impsxml.error("Error posting to {} :: {}", uri, e.getMessage());
            return null;
        }
    }
    
    private <T> olivecrypto.imps.udir.Ack postUdirRequest(String uri, T requestObj) {
        try {
        	
        	if("true".equalsIgnoreCase(restTemplateEnabled)) {
        		olivecrypto.imps.udir.Ack ack = restTemplate.postForObject(uri, requestObj, olivecrypto.imps.udir.Ack.class);
        		if( ack != null) {
        			impsxml.info("Ack received from npci::{} ", Log.toJson(ack));
        		}
        		return ack;
        	}
        	
            olivecrypto.imps.udir.Ack ack = xmlWebClient.post()
                    .uri(uri)
                    .contentType(MediaType.APPLICATION_XML)
                    .accept(MediaType.APPLICATION_XML)
                    .body(BodyInserters.fromValue(requestObj))
                    .retrieve()
                    .bodyToMono(olivecrypto.imps.udir.Ack.class)
                    .block();

            if (ack != null) {
                impsxml.info("Ack received from npci::{} ", Log.toJson(ack));
            }
            return ack;
        } catch (Exception e) {
            impsxml.error("Error posting to {} :: {}", uri, e.getMessage());
            return null;
        }
    }
}
