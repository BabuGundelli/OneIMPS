package olivecrypto.imps.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Customer extends BaseEntity {
	private static final long serialVersionUID = -6554474681289688878L;

	private Long id;
	private String name;
	private String address;
	private String customerId;
	private String accountNumber;
	private String mobileNumber;

	private String isMerchant;
	private String status;
	private String confirmationSMSRequired;

	private String city;
	private String state;

}
