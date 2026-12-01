package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CustomerSentMessage extends BaseEntity{
	public static final String SENT_STATUS_SUCCESS = "SUCCESS";
	public static final String SENT_STATUS_FAILURE = "FAILURE";
	private static final long serialVersionUID = -2993397383312491478L;

	private Long id;
	public String purpose;
	public String mobileNumber;
	public String message;
	public String appRefName;
	public String appRefId;
	public String sentStatus;
	public String failureReason;
	private Date sentDate;


}
