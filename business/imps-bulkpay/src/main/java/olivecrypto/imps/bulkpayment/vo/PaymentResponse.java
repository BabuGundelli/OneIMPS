package olivecrypto.imps.bulkpayment.vo;

import java.util.List;


public class PaymentResponse<T> {
	
	String messageHeader;
	String requestId;
	String cbsStatus;
	String cbsResponseCode;
	String rrn;
	String txnDate;
	String remiMMID;
	
	List<T> responseBeneficiaryDetails;

	public String getMessageHeader() {
		return messageHeader;
	}

	public void setMessageHeader(String messageHeader) {
		this.messageHeader = messageHeader;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getCbsStatus() {
		return cbsStatus;
	}

	public void setCbsStatus(String cbsStatus) {
		this.cbsStatus = cbsStatus;
	}

	public String getCbsResponseCode() {
		return cbsResponseCode;
	}

	public void setCbsResponseCode(String cbsResponseCode) {
		this.cbsResponseCode = cbsResponseCode;
	}

	public String getRrn() {
		return rrn;
	}

	public void setRrn(String rrn) {
		this.rrn = rrn;
	}

	public String getTxnDate() {
		return txnDate;
	}

	public void setTxnDate(String txnDate) {
		this.txnDate = txnDate;
	}

	public String getRemiMMID() {
		return remiMMID;
	}

	public void setRemiMMID(String remiMMID) {
		this.remiMMID = remiMMID;
	}

	public List<T> getResponseBeneficiaryDetails() {
		return responseBeneficiaryDetails;
	}

	public void setResponseBeneficiaryDetails(List<T> responseBeneficiaryDetails) {
		this.responseBeneficiaryDetails = responseBeneficiaryDetails;
	} 
	
	
}
