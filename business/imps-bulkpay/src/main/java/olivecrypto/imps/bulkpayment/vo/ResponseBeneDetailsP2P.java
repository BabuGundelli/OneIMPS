package olivecrypto.imps.bulkpayment.vo;


public class ResponseBeneDetailsP2P {
	
	String beneficiaryMobNo;
	String BeneficiaryName;
	String npciResponseCode;
	String npciStatus;
	
	public String getBeneficiaryMobNo() {
		return beneficiaryMobNo;
	}
	public void setBeneficiaryMobNo(String beneficiaryMobNo) {
		this.beneficiaryMobNo = beneficiaryMobNo;
	}
	public String getBeneficiaryName() {
		return BeneficiaryName;
	}
	public void setBeneficiaryName(String beneficiaryName) {
		BeneficiaryName = beneficiaryName;
	}
	public String getNpciResponseCode() {
		return npciResponseCode;
	}
	public void setNpciResponseCode(String npciResponseCode) {
		this.npciResponseCode = npciResponseCode;
	}
	public String getNpciStatus() {
		return npciStatus;
	}
	public void setNpciStatus(String npciStatus) {
		this.npciStatus = npciStatus;
	}
}
