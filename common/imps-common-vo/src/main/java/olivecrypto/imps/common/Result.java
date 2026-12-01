package olivecrypto.imps.common;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class Result<T> {

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String code;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String result;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String description;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String requestid;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String txndate;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String benename;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String rrn;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private Object data;
	@JsonIgnore
	private String latency;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String txnId;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public String adjcode;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public String adjflag;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public String adjamount;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public String adjremarks;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public String crn;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public String checksum;
	@JsonInclude(JsonInclude.Include.NON_NULL)
	public IMPSReqTrace impsReqTrace;
	
	public static Result<String> getTimeout() {
	    Result<String> re = new Result<>();
	    re.setCode("91");
	    re.setResult("TIMEOUT");
	    return re;
	  }
	  
	  public static Result<String> getSuccess() {
	    Result<String> re = new Result<>();
	    re.setCode("00");
	    re.setResult("SUCCESS");
	    return re;
	  }
	  
	  public static Result<String> getFailure(String code, String result) {
	    Result<String> re = new Result<>();
	    re.setCode(code);
	    re.setResult(result);
	    return re;
	  }
}
