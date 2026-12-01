package olivecrypto.imps.p2Fir;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.util.ImpsUtil;

@Valid
public class FIROutwardRequest {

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
	public String tranInitChannelName;

	public String isFoeignRemittance = "Y";

	public String correspondentBankIfsc;

	public String respondentAccountNumber;

	public String respondentName;

	public String originatorName;

	public String originatorId;

	public String originatorAddress;

	public String beneficiaryCustomerName;

	public String purposeCode;

	@NotNull(message = "checksum is Mandatory in the Request")
	public String checksum;

	// For UNION BANK IMPS
	public String PARTY_ID;
	public String BENE_PARTY_ID;
	public String BENE_ACCNT_TYPE;

	public long entryTime = System.currentTimeMillis();

	public String ipAddress;
	public String port;
	
	public String getLatency() {
		return ImpsUtil.getLatencyOf(entryTime);
	}
}
