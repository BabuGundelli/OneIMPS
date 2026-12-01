package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class TranLogAuto {
	
	private String id;

	private String type;

	private String subType;

	private String note;

	private String adjCode;// errorCode

	private String adjFlag;// respCode
	
	private String adjDesc;

	private String txnid;

	private String orgTxnid;

	private String orgAmount;

	private String orgTxnDate;

	private String orgRrn;

	private String initMode;

	private String ts;
	
	private Date createDate;
	
	private Date createTimestmt;

	private String initiatedBy;

	private String serverIp;
	
}