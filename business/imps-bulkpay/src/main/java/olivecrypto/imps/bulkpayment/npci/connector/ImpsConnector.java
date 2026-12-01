package olivecrypto.imps.bulkpayment.npci.connector;

import org.npci.upi.schema.Ack;
import org.npci.upi.schema.ReqChkTxn;
import org.npci.upi.schema.ReqPay;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.bulkpayment.util.ImpsXml;

public class ImpsConnector {
	
	Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	@Qualifier(value = "xmlRestTemplate")
	RestTemplate template;
 
	private String url;
    public ImpsConnector(String url) {
    	this.url =url;
    }
	
	public Ack sendReqPay(ReqPay reqPay)   {
		final String uri = url + "/ReqPay/" + reqPay.getHead().getVer() + "/urn:txnid:" + reqPay.getTxn().getId();
		logger.info("uri::::" + uri);
		Ack ack = template.postForObject(uri, reqPay, Ack.class);
		if (ack == null || (ack.getErr() != null && !ack.getErr().isEmpty())) {
			logger.info("ReqPay Ack null for rrn::{}",reqPay.getTxn().getCustRef());
			return null;
		} else {
			logger.info("uri::{} and ack::{}",uri,ImpsXml.toXml(ack));
			return ack;
		}
	}
	
	public Ack sendReqChkTxn(ReqChkTxn reqChkTxn)   {
		final String uri = url + "/ReqChkTxn/" + reqChkTxn.getHead().getVer() + "/urn:txnid:"
				+ reqChkTxn.getTxn().getId();
		logger.info("Uri::" + uri);
		Ack ack = template.postForObject(uri, reqChkTxn, Ack.class);
		if (null != ack)
			logger.info("uri::{} and ack::{}", ImpsXml.toXml(ack));
			return ack;

	}
}
