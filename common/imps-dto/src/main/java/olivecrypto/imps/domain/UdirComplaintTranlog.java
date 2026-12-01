package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class UdirComplaintTranlog {

	private long id;
	private String crn;
	private String orgrrn;
	private String orgtxnid;
	private String orgmsgid;
	private String orgamount;
	private String orgtxndate;
	private String reqadjcode;
	private String reqadjflag;
	private String reqadjdescription;
	private String reqadjamount;
	private String respadjcode;
	private String respadjflag;
	private String respadjamount;
	private String initiatedby;
	private String initiationmode;
	private String txnid;
	private String note;
	private String type;
	private String subtype;
	private String custref;
	private String approvalnum;
	private String currcycle;
	private String serverip;
	private Date createDate;

}
