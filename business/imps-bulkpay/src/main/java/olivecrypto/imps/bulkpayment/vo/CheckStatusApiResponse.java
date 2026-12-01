package olivecrypto.imps.bulkpayment.vo;

import java.util.List;

public class CheckStatusApiResponse<T> {
	
	private String messageHeader;
	private String requestId;
	private String parentRRN;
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

	public String getParentRRN() {
		return parentRRN;
	}

	public void setParentRRN(String parentRRN) {
		this.parentRRN = parentRRN;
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
