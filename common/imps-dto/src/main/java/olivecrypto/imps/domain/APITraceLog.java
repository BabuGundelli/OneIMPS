package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class APITraceLog {
	private String id;
	private String apiname;
	private Date requestlogtime;
	private Date responselogtime;
	private Date txndate;
	private String txnid;
	private String responsecode;
	private String status;
	private String serveripport;
	
}