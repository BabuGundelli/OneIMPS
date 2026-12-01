package olivecrypto.imps.p2A;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2ACheckStatus {

	@NotNull(message = "MSPID Should Be Present in Request")
	public String mspid;
	@NotNull(message = "requesttype Should Be Present in Request")
	public String requesttype;
	@NotNull(message = "requestid Should Be Present in Request")
	public String requestid;
	public String traninitchannelname;
	public String remittername;
	public String remitteraccno;
	@NotNull(message = "remittermmid Should Be Present in Request")
	public String remittermmid;
	@NotNull(message = "remittermobilenumber Should Be Present in Request")
	public String remittermobilenumber;
	public String checksum;
	public IMPSReqTrace reqTrace;
	public String txnid;
	public long entryTime=System.currentTimeMillis();
	public String ipAddress;
	public String port;
	
	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
