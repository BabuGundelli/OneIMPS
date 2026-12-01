package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ServiceChargeDetails {
	private Long id;
	private String txntype;
	private long fromamount;
	private long toamount;
	private String servicecharge;
	private String servicechargepercent;
	private Date effectivedate;
	private String createdby;
	private String channel;
	private String mspid;
	private String mobileNo;
	private String mmid;

}
