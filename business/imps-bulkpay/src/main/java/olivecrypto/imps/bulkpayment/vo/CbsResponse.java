package olivecrypto.imps.bulkpayment.vo;

import org.jpos.iso.ISOMsg;

public class CbsResponse{

	private String beneName;
	private String cbsRespCode;
	private String npciRespCode;
	private String authCode;
	
	public static CbsResponse create() {
		return new CbsResponse();
	}
	
	public String getBeneName() {
		return beneName;
	}
	public void setBeneName(String beneName) {
		this.beneName = beneName;
	}
	public String getCbsRespCode() {
		return cbsRespCode;
	}
	public void setCbsRespCode(String cbsRespCode) {
		this.cbsRespCode = cbsRespCode;
	}
	public String getNpciRespCode() {
		return npciRespCode;
	}
	public void setNpciRespCode(String npciRespCode) {
		this.npciRespCode = npciRespCode;
	}
	public String getAuthCode() {
		return authCode;
	}
	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

}

