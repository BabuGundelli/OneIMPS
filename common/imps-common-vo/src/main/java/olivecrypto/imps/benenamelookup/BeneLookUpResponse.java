package olivecrypto.imps.benenamelookup;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
@Setter
@Getter
@NoArgsConstructor
public class BeneLookUpResponse {

	public String requestid;
	public String respmessage;
	public String subprodtype;
	public String benename;
	public String respcode;
	public String txnid;
	@JsonIgnore
	public transient IMPSReqTrace impsReqTrace;
	@JsonIgnore
	public transient String ackflg="N";
}
