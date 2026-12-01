package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Getter
public class ExternalCbsTranlog implements Serializable {

	private static final long serialVersionUID = 6699205308926854346L;

	private Long id;
	private String tranlogId;
	private String rrn;
	private String txnid;
	private String refid;
	private String debitvpa;
	private String creditvpa;
	private String vertualAccNum;
	private String debitacnum;
	private String creditacnum;
	private String cbsRefId;
	private String cbsRc;
	private String tranType;
	private String mobilenumber;
	private String status;
	private String updateStatus;
	private String extServiceRc;
	private String extErrorDesc;	
	private String extRefNo;
	private String ptype;
	private Date createdAt;
}