package olivecrypto.imps.p2P;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2PNamingEnquiryRequest {

	@NotNull(message = "mspid should be present")
	public String mspid;
	@NotNull(message = "REQUEST_ID should be present")
	public String requestid;
	@NotNull(message = "requesttype should be present")
	public String requesttype;
	@NotNull(message = "remittermobilenumber should be present")
	public String remittermobilenumber;
	@NotNull(message = "remittermmid should be present")
	public String remittermmid;
	@NotNull(message = "remitteraccntnum should be present")
	public String remitteraccntnum;
	public String remittername;
	@NotNull(message = "benemobilenumber should be present")
	public String benemobilenumber;
	@NotNull(message = "benemmid should be present")
	public String benemmid;
	public String amount="00";
	public String remarks;
	public String traninitchannelname;
	public String CUSTOMER_ID;
	public String EXTERNAL_TRANSACTION_ID;
	public String DEBIT_CUSTOMER_ID;
	public String CREDIT_PAYER_NAME;
	public String CREDIT_MESSAGE;
	public String DEVICE_ID;
	public String userdata;
	public String checksum;
	public long entryTime=System.currentTimeMillis();
	public String txnid;
	public String sessionId;
	public IMPSReqTrace reqTrace;
	public String remitterMcc;
	public String beneMcc;
	public String ipAddress;
	public String port;
	
	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
