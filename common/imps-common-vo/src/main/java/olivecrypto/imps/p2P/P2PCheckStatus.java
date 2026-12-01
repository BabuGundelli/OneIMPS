package olivecrypto.imps.p2P;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2PCheckStatus {

	public IMPSReqTrace reqTrace;
	@NotNull(message = "mspid should be present")
	public String mspid; //MOB_SERVICE_PROVIDER_ID;
	@NotNull(message = "requestid should be present")
	public String requestid;
	@NotNull(message = "requesttype should be present")
	public String requesttype;
	@NotNull(message = "remittermobilenumber should be present")
	public String remittermobilenumber;
	@NotNull(message = "remittermmid should be present")
	public String remittermmid;
	public String checksum;
	public String txnid;
	
	public long entryTime = System.currentTimeMillis();
	
	public String ipAddress;
	public String port;
	
	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
