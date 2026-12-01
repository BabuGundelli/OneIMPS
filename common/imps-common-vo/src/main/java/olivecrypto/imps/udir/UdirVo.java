package olivecrypto.imps.udir;


public class UdirVo {

	public String txnid;
	public String cbsrc;
	public String adjFlag;
	public String adjCode;
	public String adjRemarks="IMPS";
	public String respCode;
	public String description;
	
	
	

	public void getSuccessCodes(String flag, String code, String resultcode, String impsdescription, String impsrc) {
		adjFlag=flag;
		adjCode=code;
		respCode=resultcode;
		description=impsdescription;
		cbsrc = impsrc;
		
	}

	
	
	public void getFailureCodes(String flag, String code, String resultcode, String impsdescription, String impsrc) {
		adjFlag=flag;
		adjCode=code;
		respCode=resultcode;
		description=impsdescription;
		cbsrc = impsrc;
	}
	
	
}