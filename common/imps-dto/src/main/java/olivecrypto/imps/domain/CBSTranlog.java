package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class CBSTranlog {
	
	private String id;
	private String txnid;
	private Date createDate;
	private String cbsdata; // CBS request data in JSON format
	private String ipport; // IP and port of the CBS server

}