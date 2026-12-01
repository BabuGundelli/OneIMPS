package olivecrypto.imps.bulkpayment.vo;

import java.math.BigDecimal;

public class BeneDetails {
	
	private String beneficiaryAccNo;
	private String beneficiaryName;
	private String beneficiaryIfsc;
	private String amount;
	private String beneficiaryMobNo;
	private String beneficiaryMMID;
	private String beneficiaryAccType;
	
	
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
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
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
}
