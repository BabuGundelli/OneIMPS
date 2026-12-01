package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class IMPSSchemeCodes {

	private long id;
	private String schemecode;
	private String txntype;
	private String action;
	private boolean processflag;
	private String createdBy;
	private Date createdDate;
	private String updatedBy;
	private Date updatedDate;
	
}
