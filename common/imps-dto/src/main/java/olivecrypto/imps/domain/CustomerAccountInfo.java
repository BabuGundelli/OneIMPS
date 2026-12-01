package olivecrypto.imps.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CustomerAccountInfo extends BaseEntity{
	private static final long serialVersionUID = -6563335374717601709L;
	public static final String STATUS_INACTIVE = "INACTIVE";
	public static final String STATUS_ACTIVE = "ACTIVE";
	public static final String STATUS_UNDER_PROCESSED = "UNDER_PROCESSED";
	public static final String STATUS_APPROVAL_PENDING = "APPROVAL_PENDING";
	public static final String STATUS_REJECTED = "REJECTED";

	private Long id;
	private String mobileNumber;
	private String status;
	private String accountNumber;
	private String branchCode;
	private String mmid;
	private String customerId;

	private String smsMobile;

	private String creditPaymentDays;


}
