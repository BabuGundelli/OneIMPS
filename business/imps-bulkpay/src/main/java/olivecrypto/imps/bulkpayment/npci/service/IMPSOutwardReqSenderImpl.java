package olivecrypto.imps.bulkpayment.npci.service;

import org.npci.upi.schema.Ack;
import org.npci.upi.schema.ReqChkTxn;
import org.npci.upi.schema.ReqPay;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.npci.connector.ImpsConnector;
import olivecrypto.imps.bulkpayment.npci.converter.OutwardMessageConverter;
import olivecrypto.imps.bulkpayment.util.ImpsXml;

@Service
public class IMPSOutwardReqSenderImpl implements IMPSOutwardReqSender {
	
	Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
    ImpsConnector impsConnntor;
	
	@Override
	public void sendToNPCI(PayReqData request) {
		log.info("Inside the SendTONpci method"+request.getRrn());
		 ReqPay reqPay = null;
		try {
			System.out.println("mcc code = " + request.getMcc());
			reqPay = OutwardMessageConverter.convert(request);
			Ack ack = impsConnntor.sendReqPay(reqPay);
			log.info("After the sending ack for reqpay::: Before resvel"+ImpsXml.toXml(ack));
			 if(null!=ack && ack.getApi().equalsIgnoreCase("ReqPay") && null!=ack.getErrorMessages() && !ack.getErrorMessages().isEmpty()) {
					if(null!=ack.getErrorMessages().get(0).getErrorCd()) {
						log.info("Negative Ack in ReqPay for MSGID:::{},and API:::{}",ack.getReqMsgId(),ack.getApi());
						String errCode = ack.getErrorMessages().get(0).getErrorCd();
						//impsService.processNegativeAckReversal(ack.getReqMsgId(),errCode);
					}
				}
			 log.info("Ack received for reqpay:::"+ImpsXml.toXml(ack));
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void sendToNPCIChxTxn(ChkTxnReqData request) {
		
		ReqChkTxn reqChkTxn = null;
		try {
			reqChkTxn = OutwardMessageConverter.convert(request);
			impsConnntor.sendReqChkTxn(reqChkTxn);
		}catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
