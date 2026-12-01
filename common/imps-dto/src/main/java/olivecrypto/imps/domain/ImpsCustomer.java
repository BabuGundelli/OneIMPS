package olivecrypto.imps.domain;

import java.io.Serializable;
import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Getter
public class ImpsCustomer implements Serializable {	

	private static final long serialVersionUID = -6554474681289688878L;
	
	private long id;
	
	private String customerId;
		
	private String name;
	
	private String address;
	
	private String mobileNumber;	
	
	private String city;
	
	private String state;
	
	private String consolidationRequired = "N";
	
	private String pin;	
	
	private String paymentRefMandate = "N";
	
	private String realtimeValidationRequired = "N";
	
	private String realtimeStatusUpdateRequired = "N";
	
	private String confirmationSMSRequired = "N";
	
	private String confirmationEmailRequired = "N";	
	
	private String mobileBankingEnabled = "N";	
	
	private String isMerchant;
	
	private String status;
	
	private String createdBy;
	
	private Date createdDate;
	
	private String updatedBy;
	
	private Date updatedDate;
	
	private String detail = "N";
	
	private String summary = "N";
	
	private String intraday = "N";
	
	private String intradayStartTime;
	
	private String intradayFrequency;
	
	private String daily = "N";
	
	private String dailyStartTime;
	
	private String weekly = "N";
	
	private String weeklyDay;
	
	private String weeklyStartTime;
	
	private String monthly = "N";
	
	private Date monthlyDate;
	
	private String accountNumber;
	
	private String emailId;
	
	private String charges;
	
}