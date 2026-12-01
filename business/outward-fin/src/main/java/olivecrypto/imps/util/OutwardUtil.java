package olivecrypto.imps.util;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.text.MessageFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

import org.jpos.iso.ISODate;
import org.jpos.iso.ISOException;
import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.ExternalMessageService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.data.service.StanService;
import olivecrypto.imps.domain.ExternalMessage;
import olivecrypto.imps.msg.PayerConstant;

@Component
@Slf4j
public class OutwardUtil {
	
	@Value("${server.port}")
	int port;
	StanService stanService;	
	PropertyService propertyService;
	ExternalMessageService externalMessageService;
	String ipAddress;
	
	public OutwardUtil(StanService stanService,PropertyService propertyService,@Nullable ExternalMessageService externalMessageService) {
		this.stanService=stanService;
		this.propertyService=propertyService;
		this.externalMessageService=externalMessageService;
	}
	
	@PostConstruct
	public void init() {
		InetAddress ipAddr = null;
		try {
			ipAddr = InetAddress.getLocalHost();
			ipAddress = ipAddr.getHostAddress();
		} catch (Exception e) {
			log.error("{} Exception while startup", e);
		}
	}
	
	public String getIpAddress() {
		return ipAddress;
	}
 
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
 
	public String getServerIpPort() {
		return ipAddress + ":" + port;
	}
	public  String maskAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.length() <= 5) {
            return accountNumber;
        }
        return "xxxx" + accountNumber.substring(accountNumber.length() - 5);
    }
	public String[] getRRN() {
		try {
			Date d = new Date();
			String s[] = new String[2];
			String enable = propertyService.findBySourceAndPropertyName("8.digit.stan", "enable").getPropertyValue();
			boolean digitenable = StringUtils.hasText(enable) && Boolean.parseBoolean(enable);
			long stan1;
			String rrn;
			if (digitenable) {
				stan1 = stanService.getNewNPCINextStan();
				log.info("stan request:{} ",stan1);
				String stan = stan1 + "";
				stan = ISOUtil.zeropad(stan, 8);
				String jd = ISODate.getJulianDate(d);
				rrn = jd + stan;
				s[0] = rrn;
				s[1] = stan;
			} else {
				stan1 = stanService.getNPCINextStan();
				log.info("stan request :{} ",stan1);
				String stan = "" + stan1;
				stan = ISOUtil.zeropad(stan, 6);
				String jd = ISODate.getJulianDate(d);
				String time = ISODate.getTime(d);
				rrn = jd + time.substring(0, 2) + stan;
				s[0] = rrn;
				s[1] = stan;
			}
			return s;
		}catch (ISOException  e) {
			log.error("Exception while Generating RRN::{}", e);
		}
		catch (Exception  e) {
			log.error("Exception while Generating RRN::{}", e);
		}
		return null;
	}
	
	public static String translateResponseCode(String code) {
		if (code.equals("000"))
			return "00"; // 000 00
		else if (code.equals("114"))
			return "52"; // 114 M5
		else if (code.equals("115"))
			return "12"; // 115 12
		else if (code.equals("116"))
			return "51"; // 116 51
		else if (code.equals("119"))
			return "M3"; // 119 57 / M3
		else if (code.equals("121"))
			return "M2"; // 121 61 / M2
		else if (code.equals("180"))
			return "M2"; // 180 61 / M2
		else if (code.equals("184"))
			return "M5";
		else if (code.equals("185"))
			return "13"; // 185 13
		else if (code.equals("800"))
			return "21"; // 800 21
		else if (code.equals("902"))
			return "12"; // 902 12
		else if (code.equals("904"))
			return "30"; // 904 30
		else if (code.equals("906"))
			return "91"; // 906 96
		else if (code.equals("907"))
			return "91"; // 907 91
		else if (code.equals("909"))
			return "91"; // 909 96
		else if (code.equals("911"))
			return "91"; // 911 91
		else if (code.equals("913"))
			return "00"; // 913 00
		else if (code.equals("333"))
			return "M1";
		else if (code.equals("331"))
			return "91";
		if (code.equals("332"))
			return "54";
		else if (code.equals("334"))
			return "41";
		else if (code.equals("335"))
			return "14";

		return "91";
	}
	
	public static long checkSum(String data) {
		byte bytes[] = data.getBytes();
		Checksum checksum = new Adler32();
		checksum.update(bytes, 0, bytes.length);
		return checksum.getValue();
	}

	public static PayerConstant getEntityType(String mcc) {
		if (!StringUtils.hasText(mcc)) {
		    return PayerConstant.ENTITY;
		}
		switch (mcc) {
		case "4814":
		case "4829":
		case "6011":
			return PayerConstant.PERSON;

		case "4513":
		case "4512":
		case "6010":
		case "6012":
			return PayerConstant.ENTITY;

		default:
			return PayerConstant.ENTITY;
		}
	}
	public  String displayMessage(String source, String template, Object[] messageArguments){
	    MessageFormat formatter = new MessageFormat("");
	    ExternalMessage em= externalMessageService.findMessage(source, template);
	    String message = em.getMessageText();
	    formatter.applyPattern(message);
	    String output = formatter.format(messageArguments);
	    return output;
	  }
	
	public static String convertPaisasToRs(String paisas){
		@SuppressWarnings("removal")
		String displayAmount = String.valueOf(new Double(new Double(paisas).doubleValue()/100).doubleValue());
		String rs = displayAmount.substring( 0 , displayAmount.indexOf(".") ) ;
		String ps = displayAmount.substring( displayAmount.indexOf(".")+1 , displayAmount.length() ) ;
		String amt = rs+"."+ISOUtil.zeropadRight( ps , 2 ) ;
		return amt;
	}
	
	public static String toPaisa(String amount) {
		BigDecimal bd = new BigDecimal(amount);
		return bd.movePointRight(2).toPlainString();
	}

	public static String removeSpecialChar(String a) {
		Pattern pt = Pattern.compile("[^a-zA-Z0-9]");
		Matcher match = pt.matcher(a);
		while (match.find()) {
			String s = match.group();
			a = a.replaceAll("\\" + s, "");
		}
		return a;
	}
	
	public static String getValueUpto(String value, int length) {
		return value != null && value.length() > length ? value.substring(0, length) : value;
	}
	
	public  String checkCIFID(String cif) {
		if(cif.length()<13) {
	    int numSpaces = 13 - cif.length();
	    cif = String.format("%-" + (cif.length() + numSpaces) + "s", cif);
		}
		if(cif.length()>13) {
			cif=cif.substring(0, 13);
		}
		return cif;
	}
}
