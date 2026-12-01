package olivecrypto.imps.bulkpayment.vo;

public class RemitterVo {
	private String customerId;
	private String accountNumber;
	private String mobileNumber;
	private String mmid;
	
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getMmid() {
		return mmid;
	}
	public void setMmid(String mmid) {
		this.mmid = mmid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getConfirmationSmsRequired() {
		return confirmationSmsRequired;
	}
	public void setConfirmationSmsRequired(String confirmationSmsRequired) {
		this.confirmationSmsRequired = confirmationSmsRequired;
	}
	public String getIfsc() {
		return ifsc;
	}
	public void setIfsc(String ifsc) {
		this.ifsc = ifsc;
	}
	private String name;
	private String confirmationSmsRequired;
	private String ifsc;
}
