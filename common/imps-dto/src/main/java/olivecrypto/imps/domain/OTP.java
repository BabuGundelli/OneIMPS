package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@NoArgsConstructor
@Getter
public class OTP implements Serializable{

	private static final long serialVersionUID = 1834134863411336135L;
	public static String STATUS_ACTIVE="ACTIVE";
	public static String STATUS_EXPIRED="EXPIRED";
	public static String STATUS_USED="USED";

	private long id;
	private String mobileNumber;
	private String mmid;
	private String accountNumber;
	private String status;
	private String otp;
	private Date expireDate;
	private String expiredBy;
	private String usedBy;
	private Date usedDate;
	private String channel;
	private String channelLimit;
	private String createdBy;
	private Date createdDate;
	
}
