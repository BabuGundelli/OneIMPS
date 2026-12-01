package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class ImpsCustomerAccount {

	private Long id;

	private String customerId;
	
	private String merchantId;
	
	private String shortName;
	
	private String accountNumber;
	
	private String aadharNumber;
	
	private String smsMobile;
	
	private String emailId;
	
	private String creditPaymentDays;
	
	private String mobileNumber;
	
	private String mmid;
	
	private String ifsc;
	
	private String isMerchant;
	
	private String address;
	
	private String confirmationSMSRequired;
	
	private String confirmationEmailRequired;
	
	private String status;
	
	private String createdBy;

	private Date createdDate;

	private String updatedBy;

	private Date updatedDate;

	private String applicatonFlag;

	private String pin;
	
	private String mobileBankingEnabled = "N";
	
}
