package olivecrypto.imps.bulk;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

import olivecrypto.imps.common.IMPSReqTrace;

@Valid
public class BulkPayOutwardRequest {

	public IMPSReqTrace reqTrace;

	public String txnid;
	public String rrn;

	@Pattern(regexp = "^[A-Za-z0-9]{0,20}$", message = "mobServiceProviderId must be alphanumeric and max 20 characters")
	public String mobServiceProviderId;

	@NotBlank(message = "requestId is Mandatory in the Request")
	@Pattern(regexp = "^[A-Za-z0-9]{1,35}$", message = "requestId must be alphanumeric and max 35 characters")
	public String requestId;

	public String requestType;

	@NotBlank(message = "remitterMobileNumber is Mandatory in the Request")
	@Pattern(regexp = "^[0-9]{1,15}$", message = "remitterMobileNumber must be numeric and max 15 digits")
	public String remitterMobileNumber;

//	@NotBlank(message = "remitterMmid is Mandatory in the Request")
	@Pattern(regexp = "^[0-9]{0,7}$", message = "remitterMmid must be numeric and max 7 digits")
	public String remitterMmid;

//	@NotBlank(message = "remitterId is Mandatory in the Request")
	@Pattern(regexp = "^[A-Za-z0-9]{0,30}$", message = "remitterId must be alphanumeric and max 30 characters")
	public String remitterId;

	@NotBlank(message = "remitterAccntNum is Mandatory in the Request")
	@Pattern(regexp = "^[A-Za-z0-9]{1,30}$", message = "remitterAccntNum must be alphanumeric and max 30 characters")
	public String remitterAccntNum;

	@Pattern(regexp = "^$|^.{0,99}$$", message = "remitterName will allow all characters and max length is 99")
	public String remitterName;

	@NotBlank(message = "tranInitChannelName is Mandatory in the Request")
	@Pattern(regexp = "^[A-Za-z]{1,10}$", message = "tranInitChannelName must contain only alphabets and max 10 characters")
	public String tranInitChannelName;

//	@Pattern(regexp = "^[A-Za-z0-9 ]$", message = "remarks must be alphanumeric and max 100 characters")
	public String remarks;

	public String remitterAccType;

//	@NotBlank(message = "totalBeneCount is Mandatory in the Request")
	@Pattern(regexp = "^[0-9]{0,3}$", message = "totalBeneCount must be numeric and max 3 digits")
	public String totalBeneCount;

//	@NotBlank(message = "totalAmount is Mandatory in the Request")
	@Pattern(regexp = "^[0-9]+(\\.[0-9]{0,2})?$", message = "totalAmount must be numeric with up to 2 decimal places")
	public String totalAmount;

	public String mccCode;
	public String stan;
	public String auxRc;

	@NotEmpty(message = "beneficiaries list is Mandatory in the Request")
	@Valid
	public List<BulkBeneficiary> beneficiaries;

	public String ipAddress;
	public String port;

	public long entryTime = System.currentTimeMillis();

	public String getLatency() {
		return "";
		// ImpsUtil.getLatencyOf(entryTime);
	}
}