package olivecrypto.imps.bulkpayment.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "imps.server")
@Data
public class ImpsPnbServerProperties {
	
	private String bankShortCode;
	private String orgId;
	private long channelTimeOut;
	private String remiMMID;
	private String remitterBankIfsc;
	
	private String creditaccount;
	private String cbsOffusHostMux;
	private Long cbsTimeOut;
	private long chkTxnChannelTimeout;
	
	private long npciReqPayTimeOut;
	
	private String reversalDebitAccount;
	
	
}
