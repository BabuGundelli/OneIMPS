package olivecrypto.imps.p2A;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.p2Fir.FIRrequest;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2AOutwardRequest {

	public IMPSReqTrace reqTrace;
	public String txnid;
	@NotNull(message = "mob_service_provider_id is Mandatory in the Request")
	public String mobServiceProviderId;
	@NotNull(message = "request_id is Mandatory in the Request")
	public String requestId;
	@NotNull(message = "request_type is Mandatory in the Request")
	public String requestType;
	@NotNull(message = "remitter_mobile_number is Mandatory in the Request")
	public String remitterMobileNumber;
	@NotNull(message = "remitter_mmid is Mandatory in the Request")
	public String remitterMmid;
	@NotNull(message = "remitter_accnt_num is Mandatory in the Request")
	public String remitterAccntNum;
	public String remitterName;
	@NotNull(message = "bene_accnt_num is Mandatory in the Request")
	public String beneAccntNum;
	@NotNull(message = "bene_ifsc is Mandatory in the Request")
	public String beneIfsc;
	@NotNull(message = "amount is Mandatory in the Request")
	public String amount;
	public String remarks;
	@NotNull(message = "tranInitChannelName is Mandatory in the Request")
	public String tranInitChannelName;
	public String checksum;
	public String chequeDetails;
	public String beneName;
	public String customerId;
	public String externalTransactionId;
	public String debitCustomerId;
	public String creditPayerName;
	public String creditMessage;
	public String deviceId;
	public String userData;
	public String sessionId;
	public String crnNumber;
	public String chequeDate;
	public long entryTime = System.currentTimeMillis();

	// For UBI BANK IMPS
	public String partyId;
	public String benePartyId;
	public String charges;
	public String mccCode;
	public String instrumentType;
	public String instrumentNo;
	public String ipAddress;
	public String port;
	public FIRrequest fir;
	public String rptCode;
	public String beneAccntType;
	public String channelKey;

	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
