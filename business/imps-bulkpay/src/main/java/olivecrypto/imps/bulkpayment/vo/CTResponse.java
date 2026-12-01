package olivecrypto.imps.bulkpayment.vo;

import java.util.List;

public class CTResponse<T> {
	
	private String messageHeader;
	private String requestId;
	private String rrn;
	private String txnDate;
	
	private List<T> responseBeneficiaryDetails;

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

	public List<T> getResponseBeneficiaryDetails() {
		return responseBeneficiaryDetails;
	}

	public void setResponseBeneficiaryDetails(List<T> responseBeneficiaryDetails) {
		this.responseBeneficiaryDetails = responseBeneficiaryDetails;
	}
}
