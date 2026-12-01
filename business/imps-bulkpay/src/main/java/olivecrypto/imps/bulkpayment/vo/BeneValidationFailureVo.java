package olivecrypto.imps.bulkpayment.vo;

import java.math.BigDecimal;

public class BeneValidationFailureVo {
	
	private Long id;
	private String requestId;
	private String channelId;
	private String requestType;
	private String remitterMobNum;
	private String remitterAccNum;
	private String remitterIFSC;
	private String remitterAccType;
	private String txntype;
	private BigDecimal amount;
	private String beneAccNum;
	private String BeneName;
	private String beneIfsc;
	private String beneAccType;
	private String responseCode;
	private String status;
	private String failureReason;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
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
	public String getRequestType() {
		return requestType;
	}
	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}
	public String getRemitterMobNum() {
		return remitterMobNum;
	}
	public void setRemitterMobNum(String remitterMobNum) {
		this.remitterMobNum = remitterMobNum;
	}
	public String getRemitterAccNum() {
		return remitterAccNum;
	}
	public void setRemitterAccNum(String remitterAccNum) {
		this.remitterAccNum = remitterAccNum;
	}
	public String getRemitterIFSC() {
		return remitterIFSC;
	}
	public void setRemitterIFSC(String remitterIFSC) {
		this.remitterIFSC = remitterIFSC;
	}
	public String getRemitterAccType() {
		return remitterAccType;
	}
	public void setRemitterAccType(String remitterAccType) {
		this.remitterAccType = remitterAccType;
	}
	public String getTxntype() {
		return txntype;
	}
	public void setTxntype(String txntype) {
		this.txntype = txntype;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getBeneAccNum() {
		return beneAccNum;
	}
	public void setBeneAccNum(String beneAccNum) {
		this.beneAccNum = beneAccNum;
	}
	public String getBeneName() {
		return BeneName;
	}
	public void setBeneName(String beneName) {
		BeneName = beneName;
	}
	public String getBeneIfsc() {
		return beneIfsc;
	}
	public void setBeneIfsc(String beneIfsc) {
		this.beneIfsc = beneIfsc;
	}
	public String getBeneAccType() {
		return beneAccType;
	}
	public void setBeneAccType(String beneAccType) {
		this.beneAccType = beneAccType;
	}
	public String getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(String responseCode) {
		this.responseCode = responseCode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getFailureReason() {
		return failureReason;
	}
	public void setFailureReason(String failureReason) {
		this.failureReason = failureReason;
	}
}
