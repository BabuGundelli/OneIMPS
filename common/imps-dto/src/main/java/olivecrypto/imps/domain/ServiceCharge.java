package olivecrypto.imps.domain;

import java.util.Date;

import lombok.Data;

@Data
public class ServiceCharge {

	private Long id;
	private String txnType;
	private long fromAmount;
	private long toAmount;
	private String serviceCharge;
	private String serviceChargePercent;
	private Date effectiveDate;
	private String createdBy;
	private String channel;
	private String mspId;
	private String mobileNo;
	private String mmid;

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getMmid() {
		return mmid;
	}

	public void setMmid(String mmid) {
		this.mmid = mmid;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTxnType() {
		return txnType;
	}

	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}

	public long getFromAmount() {
		return fromAmount;
	}

	public void setFromAmount(long fromAmount) {
		this.fromAmount = fromAmount;
	}

	public long getToAmount() {
		return toAmount;
	}

	public void setToAmount(long toAmount) {
		this.toAmount = toAmount;
	}

	public String getServiceCharge() {
		return serviceCharge;
	}

	public void setServiceCharge(String serviceCharge) {
		this.serviceCharge = serviceCharge;
	}

	public String getServiceChargePercent() {
		return serviceChargePercent;
	}

	public void setServiceChargePercent(String serviceChargePercent) {
		this.serviceChargePercent = serviceChargePercent;
	}

	public Date getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getChannel() {
		return channel;
	}

	public void setChannel(String channel) {
		this.channel = channel;
	}

	public String getMspId() {
		return mspId;
	}

	public void setMspId(String mspId) {
		this.mspId = mspId;
	}

}
