package olivecrypto.imps.util;

public class IMPSValidationException extends Exception {

	private static final long serialVersionUID = 1L;

	private String code;
	private String description;
	private String requestId;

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

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public IMPSValidationException() {
		super();
	}

	public IMPSValidationException(String code, String description) {
		super();
		this.code = code;
		this.description = description;
	}

	public IMPSValidationException(String code, String description, String requestId) {
		super();
		this.code = code;
		this.description = description;
		this.requestId = requestId;
	}

	public String print() {
		return "code:" + code + ", desc:" + description + "requestId" + requestId;
	}
}
