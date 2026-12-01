package olivecrypto.imps.bulkpayment.exception;

import java.util.List;

public class ImpsException extends Exception {

	private static final long serialVersionUID = 6149891314408251760L;
	public String code;
	public String description;
	private List<String> errors;

	
	public ImpsException(String code, String description) {
		this.code=code;
		this.description = description;
		
	}

	public ImpsException(String code, List<String> errors) {
		this.code = code;
		this.errors = errors;
	}
	
	
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public List<String> getErrors() {
		return errors;
	}

	public void setErrors(List<String> errors) {
		this.errors = errors;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	

}
