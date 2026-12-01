package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class TranRequestLog implements Serializable, Cloneable {
	private static final long serialVersionUID = 1L;

	private Long id;
	private String requestId;
	private String serviceProviderId;
	private String remittorMobileNumber;
	private String remittorMMID;
	private String remittorAccountNumber;
	private String amount;
	private String beneMobileNumber;
	private String beneMMID;
	private String beneAccountNumber;
	private String aadharNumber;
	private String beneName;
	private String beneIFSC;
	private String remarks;
	private String remittorName;
	private Date txnDate;
	private String status;
	private String charges;
	
	/** PNB */
	private String checksum;
	private String channelName;
	private String requestType;
	private String additionalInfo1;
	private String additionalInfo2;
	private String additionalInfo3;

}
