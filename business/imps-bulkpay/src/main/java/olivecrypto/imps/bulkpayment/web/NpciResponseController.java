package olivecrypto.imps.bulkpayment.web;

import java.util.List;

import org.npci.upi.schema.Ack;
import org.npci.upi.schema.ErrorMessage;
import org.npci.upi.schema.RespChkTxn;
import org.npci.upi.schema.RespPay;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import olivecrypto.imps.bulkpayment.api.ChkTxnRespData;
import olivecrypto.imps.bulkpayment.api.PayRespData;
import olivecrypto.imps.bulkpayment.npci.converter.InwardMessageConverter;
import olivecrypto.imps.bulkpayment.service.P2ARespPayService;
import olivecrypto.imps.bulkpayment.service.RespChkTxnService;
import olivecrypto.imps.bulkpayment.util.ImpsXml;
import olivecrypto.imps.bulkpayment.util.MessageUtil;
import olivecrypto.imps.bulkpayment.util.XMLUtil;

@Controller
public class NpciResponseController {
	
	Logger log = LoggerFactory.getLogger(this.getClass()); 
	
	@Autowired
	P2ARespPayService p2aRespPayService;
	
	@Autowired
	RespChkTxnService respChkTxnService;
	
	@RequestMapping(method = RequestMethod.POST, value = "/imps/RespPay/{version}/urn:txnid:{txnId}",consumes = {MediaType.APPLICATION_XML_VALUE },produces = {MediaType.APPLICATION_XML_VALUE})
	public @ResponseBody Ack respPay(@RequestBody RespPay respPay) {
		try {
		System.out.println("Response received in Bulk service ::");
		PayRespData payRespData = InwardMessageConverter.convert(respPay);
		log.info("RespPay>>{}",ImpsXml.toXml(respPay));
		p2aRespPayService.processP2ARespPay(payRespData);
		return getAck(respPay.getHead().getMsgId(), XMLUtil.RESPPAY_API, null);
		}catch (Exception e) {
			System.out.println("Exception respPay");
			e.printStackTrace();
			return null;
		}
	}
	
	@RequestMapping(method = RequestMethod.POST, value = "/imps/RespChkTxn/{version}/urn:txnid:{txnId}",consumes = {MediaType.APPLICATION_XML_VALUE },produces = {MediaType.APPLICATION_XML_VALUE})
	public @ResponseBody Ack respChkTxn(@RequestBody RespChkTxn respChkTxn) {
		try {
		ChkTxnRespData chkTxnRespData = InwardMessageConverter.convert(respChkTxn);
		respChkTxnService.processP2ARespChkTxn(chkTxnRespData);
		
		return getAck(respChkTxn.getHead().getMsgId(), XMLUtil.RESPCHKTXN_API, null);
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	protected Ack getAck(String msgId, String api, List<ErrorMessage> list) {
		Ack ack = MessageUtil.getAck(msgId, api, list);
		log.info("Ack>>{}",ImpsXml.toXml(ack));
		return ack;
	}
}
