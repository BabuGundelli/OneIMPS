package olivecrypto.imps.p2A;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2ANamingInquiryRequest {
	
	@NotNull(message = "MSPID Should Be Present in Request")
	public String mspid;
	@NotNull(message = "requesttype Should Be Present in Request")
	public String requesttype;
	@NotNull(message = "requestid Should Be Present in Request")
	public String requestid;
	public String tranchannel;
	public String remittername;
	@NotNull(message = "remitteraccno Should Be Present in Request")
	public String remitteraccno;
	@NotNull(message = "remittermmid Should Be Present in Request")
	public String remittermmid;
	@NotNull(message = "remittermobilenumber Should Be Present in Request")
	public String remittermobilenumber;
	public String benename;
	@NotNull(message = "beneaccno Should Be Present in Request")
	public String beneaccno;
	@NotNull(message = "beneifsc Should Be Present in Request")
	public String beneifsc;
	public String remitterifsc;
	public String remarks;
	public String txnid;
	public String amount = "0";
	public String checksum;
	public String rptcode;
	public long entryTime=System.currentTimeMillis();
	public String ipAddress;
	public String port;
	public IMPSReqTrace reqTrace;
	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
