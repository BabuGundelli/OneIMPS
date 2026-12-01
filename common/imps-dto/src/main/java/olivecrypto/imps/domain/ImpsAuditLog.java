package olivecrypto.imps.domain;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ImpsAuditLog {

	private String id;
	private String api;
	private int updatedrecords;
	private int newrecords;
	private Date updatedDate;
	private Date createdDate;
	private String ipaddress;
	private String status;
	private String txnid;
	private String port;
	
}
