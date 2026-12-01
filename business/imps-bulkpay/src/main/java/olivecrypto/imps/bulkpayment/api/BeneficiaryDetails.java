package olivecrypto.imps.bulkpayment.api;

import java.math.BigDecimal;

public class BeneficiaryDetails {
	
	private String beneficiaryAccNo;
	private String beneficiaryName;
	private String beneficiaryIfsc;
	private BigDecimal amount;
	private String beneficiaryMobNo;
	private String beneficiaryMMID;
	private String beneficiaryAccType;
	private String rrn;
	private String txnid;
	private Integer sequenceId;

	public String getTxnid() {
		return txnid;
	}
	public void setTxnid(String txnid) {
		this.txnid = txnid;
	}
	
	public String getBeneficiaryAccNo() {
		return beneficiaryAccNo;
	}
	public void setBeneficiaryAccNo(String beneficiaryAccNo) {
		this.beneficiaryAccNo = beneficiaryAccNo;
	}
	public String getBeneficiaryName() {
		return beneficiaryName;
	}
	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}
	public String getBeneficiaryIfsc() {
		return beneficiaryIfsc;
	}
	public void setBeneficiaryIfsc(String beneficiaryIfsc) {
		this.beneficiaryIfsc = beneficiaryIfsc;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getBeneficiaryMobNo() {
		return beneficiaryMobNo;
	}
	public void setBeneficiaryMobNo(String beneficiaryMobNo) {
		this.beneficiaryMobNo = beneficiaryMobNo;
	}
	public String getBeneficiaryMMID() {
		return beneficiaryMMID;
	}
	public void setBeneficiaryMMID(String beneficiaryMMID) {
		this.beneficiaryMMID = beneficiaryMMID;
	}
	public String getBeneficiaryAccType() {
		return beneficiaryAccType;
	}
	public void setBeneficiaryAccType(String beneficiaryAccType) {
		this.beneficiaryAccType = beneficiaryAccType;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public Integer getSequenceId() {
		return sequenceId;
	}
	public void setSequenceId(Integer sequenceId) {
		this.sequenceId = sequenceId;
	}
}
