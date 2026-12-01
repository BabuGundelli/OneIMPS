package olivecrypto.imps.common;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.text.MessageFormat;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jpos.iso.ISOUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.ExternalMessageService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.ExternalMessage;
import olivecrypto.imps.util.ResultCode;

@Component
@Slf4j
public class InwardUtil {

	PropertyService propertyService;
	ExternalMessageService externalMessageService;

	@Value("${server.port}")
	int port;

	public InwardUtil(PropertyService propertyService, @Nullable ExternalMessageService externalMessageService) {
		this.externalMessageService = externalMessageService;
		this.propertyService = propertyService;
	}

	@Value("${m1.to.12.inwardp2p:true}")
	private String inwardp2p;

	@Value("${m1.to.12.ifsc.enable:true}")
	private String enableIfsc;
	
	@Value("${ubi.trace.enable:false}")
	private boolean traceEnable;

	String ipAddress;

	@PostConstruct
	public void inti() {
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

	public String m1To12RcChanges(String remitterIfsc, IMPSReqTrace req, String rc) {
		try {
			String responseconfig = propertyService.findBySourceAndPropertyName("m1.to.12.enable", "inward")
					.getPropertyValue();
			if (Boolean.parseBoolean(responseconfig)) {
				if (!Boolean.parseBoolean(inwardp2p) && req.apiName.contains("P2P")) {
					return rc;
				}
 
				if (!Boolean.parseBoolean(enableIfsc)) {
 
					rc = ResultCode.INVALID_TRANSACTION;
					return rc;
 
				} else {
					String ifsccodes = propertyService.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes")
							.getPropertyValue();
					if (StringUtils.hasText(ifsccodes)) {
						log.info("{}::{} Response code change from M1 to 12 enabled::{},rc:{} RemitterIfsc:{}",
								req.txnId, req.apiName, responseconfig, rc, remitterIfsc);
						if (remitterIfsc != null && !Arrays.stream(ifsccodes.split(",")).map(String::trim)
								.anyMatch(remitterIfsc::equalsIgnoreCase)) {
							rc = ResultCode.INVALID_TRANSACTION;
						}
 
					} else {
						log.info("ifsccodes not configured for M1 to 12 disabled for rrn:{}", req.txnId);
					}
				}
			} else {
				log.info("Response code change from M1 to 12 disabled for rrn:{}", req.txnId);
			}
 
		} catch (Exception e) {
			log.error("{}::{} Exception while m1 to 12 response changes: details:{}", req.txnId, req.apiName, e);
		}
		return rc;
	}

	public String displayMessage(String source, String template, Object[] messageArguments) {
		MessageFormat formatter = new MessageFormat("");
		ExternalMessage em = externalMessageService.findMessage(source, template);
		String message = em.getMessageText();
		formatter.applyPattern(message);
		String output = formatter.format(messageArguments);
		return output;
	}

	public static String convertPaisasToRs(String paisas) {
		@SuppressWarnings("removal")
		String displayAmount = String.valueOf(new Double(new Double(paisas).doubleValue() / 100).doubleValue());
		String rs = displayAmount.substring(0, displayAmount.indexOf("."));
		String ps = displayAmount.substring(displayAmount.indexOf(".") + 1, displayAmount.length());
		String amt = rs + "." + ISOUtil.zeropadRight(ps, 2);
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

	public void markAsyncCompleted(IMPSReqTrace impsReqTrace) {
	    if (traceEnable) {
	        completeTrace(impsReqTrace);
	        return;
	    }
	    Object value = impsReqTrace.contextMap.get("ASYNC_REMAINING");
	    if (value instanceof AtomicInteger counter && counter.decrementAndGet() == 0) {
	        completeTrace(impsReqTrace);
	    }
	}

	private void completeTrace(IMPSReqTrace impsReqTrace) {
	    impsReqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
	    impsReqTrace.log();
	}

}
