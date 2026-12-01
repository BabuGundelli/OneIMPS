package olivecrypto.imps.bulkpayment.vo;

import java.util.Date;

public class CheckStatusApiRequest {
	
	private String requestId;
	private String parentRRN;
	private Date txnDate;
	private String channelId;
	private String remitterAccountNumber;
	
	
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
	public Date getTxnDate() {
		return txnDate;
	}
	public void setTxnDate(Date txnDate) {
		this.txnDate = txnDate;
	}
	public String getChannelId() {
		return channelId;
	}
	public void setChannelId(String channelId) {
		this.channelId = channelId;
	}
	public String getRemitterAccountNumber() {
		return remitterAccountNumber;
	}
	public void setRemitterAccountNumber(String remitterAccountNumber) {
		this.remitterAccountNumber = remitterAccountNumber;
	}
}
