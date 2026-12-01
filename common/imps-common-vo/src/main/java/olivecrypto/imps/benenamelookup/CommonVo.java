package olivecrypto.imps.benenamelookup;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;

@Setter
@Getter
@NoArgsConstructor
public class CommonVo {

	public String requestid;
	public String payload;
	@JsonIgnore
	public transient IMPSReqTrace impsReqTrace;

}
