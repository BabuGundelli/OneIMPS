package olivecrypto.imps.bulkpayment.vo;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;


public class PaymentRequest {
	
	@Pattern(regexp = "^[0-9]{1,20}$", message = "Invalid Request Id /length should be maximum 20")
	@NotBlank(message = "Request Id should not be blank")
	private String requestId;
	
	@Pattern(regexp = "")
	@NotBlank(message = "Channel Id should not be blank")
	private String channelId;
	private String custId;
	private String remitterName;
	private String remitterMobNo;
	private String remitterAccNo;
	private String remitterIFSC;
	private String remitterAcctype;
	private String remitterLocation;
	private String remitterPincode;
	private String txnRemarks;
	private String txnType;
	
	private List<BeneDetails> beneficiaryDetails;

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getChannelId() {
		return channelId;
	}

	public void setChannelId(String channelId) {
		this.channelId = channelId;
	}

	public String getCustId() {
		return custId;
	}

	public void setCustId(String custId) {
		this.custId = custId;
	}

	public String getRemitterName() {
		return remitterName;
	}

	public void setRemitterName(String remitterName) {
		this.remitterName = remitterName;
	}

	public String getRemitterMobNo() {
		return remitterMobNo;
	}

	public void setRemitterMobNo(String remitterMobNo) {
		this.remitterMobNo = remitterMobNo;
	}

	public String getRemitterAccNo() {
		return remitterAccNo;
	}

	public void setRemitterAccNo(String remitterAccNo) {
		this.remitterAccNo = remitterAccNo;
	}

	public String getRemitterIFSC() {
		return remitterIFSC;
	}

	public void setRemitterIFSC(String remitterIFSC) {
		this.remitterIFSC = remitterIFSC;
	}

	public String getRemitterAcctype() {
		return remitterAcctype;
	}

	public void setRemitterAcctype(String remitterAcctype) {
		this.remitterAcctype = remitterAcctype;
	}

	public String getRemitterLocation() {
		return remitterLocation;
	}

	public void setRemitterLocation(String remitterLocation) {
		this.remitterLocation = remitterLocation;
	}

	public String getRemitterPincode() {
		return remitterPincode;
	}

	public void setRemitterPincode(String remitterPincode) {
		this.remitterPincode = remitterPincode;
	}

	public String getTxnRemarks() {
		return txnRemarks;
	}

	public void setTxnRemarks(String txnRemarks) {
		this.txnRemarks = txnRemarks;
	}

	public String getTxnType() {
		return txnType;
	}

	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}

	public List<BeneDetails> getBeneficiaryDetails() {
		return beneficiaryDetails;
	}

	public void setBeneficiaryDetails(List<BeneDetails> beneficiaryDetails) {
		this.beneficiaryDetails = beneficiaryDetails;
	}
	
	
}
