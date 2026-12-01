package olivecrypto.imps.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;
/**
 * Bulk OC 132 PNB 
 **/
@Data
public class CheckStatus implements Serializable {

	private static final long serialVersionUID = -2330170385304087740L;

	private Long id;

	private String source;

	private Date txndate;

	private String messagetype;

	private String processingcode;

	private String traninfo;

	private String trantype;

	private BigDecimal amount;

	private String merchantid;

	private String mid;

	private String tid;

	private String rrn;

	private String stan;

	private String responsecode;

	private String auxmid;

	private String auxtid;

	private String auxrrn;

	private String auxstan;

	private String auxrc;

	private String tranChannel;

	// Bene Details
	private String beneMobileNumber;

	private String beneMMID;

	private String beneaccountnumber;

	private String benename;

	private String beneifsc;

	private String beneAadhar;

	private String mspId;

	private String mcc;

	// Remittor Details
	private String remittorMobileNumber;

	private String remittormmid;

	private String remittoraccountnumber;

	private String remittorname;

	private String remarks;

	private String creditaccountnumber;

	private String debitaccountnumber;

	private String merchantrefnumber;

	// Settlement date
	private Date settlementdate;

	private Date postingdate;

	private String postingstatus;

	private String postingstatus2;

	private String reversalrequired;

	private boolean isreversed;

	private Long prevtranid;

	private Long reconid;

	private long duration;

	private long outstanding;

	private String status;

	private String failurecode;

	private String authcode;

	private String auxauthcode;

	private String failureReason;

	private String requestid;

	private String beneId;

	private String remittorId;

	// Foreign Inward Remittance Related
	private String correspondentBankIfsc;

	private String respondentAccountNo;

	private String respondentName;

	private String originatorName;

	private String originatorId;

	private String originatorAddress;

	private String beneficiaryCustomerName;

	private String purposeCode;

	private String sentToNpci;

	private String isLateGood;

	private String acquirerId;

	private String tenant;

	private String remittorNbin;

	// UPI / Transaction Details
	private String txnid;

	private String msgId;

	private String initiationMode;

	private String purpose;

	private String subType;

	private String originalTS;

	private String refCategory;

	private String serverIp;

	// Bulk Payments
	private String seqId;

	private Long parantId;

	private Long totalBeneCount;

	private String parentRrn;

	private String parentTxnid;
}