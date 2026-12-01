package olivecrypto.imps.exception;

public class IMPSException extends Exception {

	private static final long serialVersionUID = 1L;
	
	private String code;
	private String description;
	

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public IMPSException() {
		super();
	}

	public IMPSException(String code) {
		super();
		this.code = code;
	}

	public IMPSException(String code, String description) {
		super();
		this.code = code;
		this.description = description;
	}

	public String print() {
		return "code:"+code+", desc:"+description;
	}
}
