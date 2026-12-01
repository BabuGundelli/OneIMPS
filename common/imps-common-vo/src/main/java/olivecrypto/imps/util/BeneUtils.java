package olivecrypto.imps.util;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ErrorMessage;

public class BeneUtils {

	private static Logger log=LoggerFactory.getLogger(BeneUtils.class);
	
	public static String getBankTxnid(String bankCode) {
		return getBankCode(bankCode) + UUID.randomUUID().toString().replace("-", "");
	}
	
	public static String getBankMessageId(String bankCode) {
		return getBankCode(bankCode) + UUID.randomUUID().toString().replace("-", "");
	}
	public static String getBankCode(String bankCode) {
		if (!isEmpty(bankCode) && bankCode.length() >= 3)
			return bankCode.substring(0, 3).toUpperCase();
		return "NPC";
	}
	public static boolean isEmpty(String val) {
		return val == null || val.trim().isEmpty();
	}
	
	
	public static XMLGregorianCalendar getDate() {

	    try {
	        GregorianCalendar c = new GregorianCalendar();
	        c.setTime(new Date());
	        return DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
	    } catch (DatatypeConfigurationException e) {
	        log.error("DatatypeConfigurationException ", e);

	        try {
	            return DatatypeFactory.newInstance()
	                    .newXMLGregorianCalendar(new GregorianCalendar());
	        } catch (DatatypeConfigurationException ex) {
	            log.error("Fallback DatatypeConfigurationException ", ex);
	            return javax.xml.datatype.DatatypeFactory.newDefaultInstance()
	                    .newXMLGregorianCalendar();
	        }
	    }
	}

	
	public static Ack getAck(String msgId, String api, List<ErrorMessage> list) {
		Ack ack = new Ack();
		ack.setReqMsgId(msgId);
		ack.setTs(getDate().toString());
		ack.setApi(api);

		if (list != null && !list.isEmpty()) {
			ack.setErr("01");
			ack.getErrorMessages().addAll(list);
		}

		return ack;
	}
	

	public static String getPayee(List<Detail> details,AccountDetailType name) {
		Map<AccountDetailType,String> payeeAccDetailMap =  details
	   			 .stream()
	   			 .filter(c -> c.getName()!= null)
	   			 .collect(Collectors.toMap(Detail::getName, Detail::getValue));
		if(payeeAccDetailMap.containsKey(name))return payeeAccDetailMap.get(name);
		return null;
	}
}
