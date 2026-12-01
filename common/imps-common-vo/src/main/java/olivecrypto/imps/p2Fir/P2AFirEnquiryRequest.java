package olivecrypto.imps.p2Fir;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2AFirEnquiryRequest {
	
	public IMPSReqTrace reqTrace;
	
	@NotNull(message = "mspid is required")
	public String mspid;
	@NotNull(message = "requestid is required")
	public String requestid;
	@NotNull(message = "requesttype is required")
	public String requesttype;
	@NotNull(message = "remittermobilenumber is required")
	public String remittermobilenumber;
	@NotNull(message = "remittermmid is required")
	public String remittermmid;
	public String txnid;
	public String checksum;
	public long entryTime = System.currentTimeMillis();

	public String ipAddress;
	public String port;
	
	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
