package olivecrypto.imps.bulkpayment.exception;


public class ValidationException  extends Exception {
	
	private static final long serialVersionUID = 6906104564354437134L;
	String code;
	String desc;
	public ValidationException(String code,String desc) {
		//log.info(" CODE :"+code +" desc :"+desc);
		this.code=code;
		this.desc = desc;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getDesc() {
		return desc;
	}
	public void setDesc(String desc) {
		this.desc = desc;
	}
	
}
