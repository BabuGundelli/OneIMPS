package olivecrypto.imps.bulkpayment.vo;



public class ResponseBeneDetailsP2A {
	
	String beneficiaryAccNo;
	String beneficiaryName;
	String npciResponseCode;
	String npciStatus;
	String seqNum;
	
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
	public String getSeqNum() {
		return seqNum;
	}
	public void setSeqNum(String seqNum) {
		this.seqNum = seqNum;
	}
	
}
