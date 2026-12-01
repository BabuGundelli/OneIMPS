package olivecrypto.imps.bulk;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Data
public class CheckStatusRequest {
	public String mspid;
	
	public String requestType;
	
	@NotBlank(message = "requestId is Mandatory in the Request")
	@Pattern(regexp = "^[A-Za-z0-9]{1,35}$", message = "requestId must be alphanumeric and max 35 characters")
	public String requestId;
	
	public String traninitchannelname;
	
	public String remittername;
	
	@NotBlank(message = "remitterAccntNum is Mandatory in the Request")
	@Pattern(regexp = "^[A-Za-z0-9]{1,30}$", message = "remitterAccntNum must be alphanumeric and max 30 characters")
	public String remitterAccntNum;
	
	@Pattern(regexp = "^[0-9]{0,7}$", message = "remitterMmid must be numeric and max 7 digits")
	public String remitterMmid;
	
	@NotBlank(message = "remitterMobileNumber is Mandatory in the Request")
	@Pattern(regexp = "^[0-9]{1,15}$", message = "remitterMobileNumber must be numeric and max 15 digits")
	public String remitterMobileNumber;
	
	public IMPSReqTrace reqTrace;
	
	public String txnid;
	public String rrn;
	public String stan;
	public long entryTime = System.currentTimeMillis();
	public String ipAddress;
	public String port;

	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
