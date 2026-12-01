package olivecrypto.imps.p2P;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class P2POutwardRequest {

	public String txnid;
	public IMPSReqTrace reqTrace;
	@NotNull(message = "mob_service_provider_id is Mandatory in the Request")
	public String mobServiceProviderId;
	@NotNull(message = "request_id is Mandatory in the Request")
	public String requestId;
	@NotNull(message = "requestType is Mandatory in the Request")
	public String requestType;
	@NotNull(message = "remitter_mobile_number is Mandatory in the Request")
	public String remitterMobileNumber;
	@NotNull(message = "remitterMmid is Mandatory in the Request")
	public String remitterMmid;
	@NotNull(message = "remitter_accnt_num is Mandatory in the Request")
	public String remitterAccntNum;
	public String remitterName;
	@NotNull(message = "beneMobileNumber is Mandatory in the Request")
	public String beneMobileNumber;
	@NotNull(message = "beneMmid is Mandatory in the Request")
	public String beneMmid;
	@NotNull(message = "amount is Mandatory in the Request")
	public String amount;
	public String remarks;
	@NotNull(message = "tranInitChannelName is Mandatory in the Request")
	public String tranInitChannelName;
	public String customerId;
	public String externalTransactionId;
	public String debitCustomerId;
	public String creditPayerName;
	public String creditMessage;
	public String deviceId;
	public String userData;
	public String sessionId;
	public String checksum;
	// UBI / Bank-specific fields 
    public String partyId;
    public String benePartyId;
    public String isForeignRemittance;
    public String correspondentBankIfsc;
    public String respondentAccountNo;
    public String respondentName;
    public String originatorName;
    public String originatorId;
    public String originatorAddress;
    public String beneficiaryCustomerName;
    public String purposeCode;
    public String charges;
    public String beneName;
    public String mccCode;
    public String channelKey;
	public long entryTime = System.currentTimeMillis();
	
	public String ipAddress;
	public String port;

	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
