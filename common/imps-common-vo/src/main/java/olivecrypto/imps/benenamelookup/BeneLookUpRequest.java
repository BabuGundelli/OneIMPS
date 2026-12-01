package olivecrypto.imps.benenamelookup;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;

@Setter
@Getter
@NoArgsConstructor
@SuppressWarnings("squid:S1104")
public class BeneLookUpRequest {

	public String requestid; // Unique Identifier.
	public String accountnumber; // BENE ACNUMBER
	public String ifsc; // BENE IFSC
	public String sourcechannelidentifier; // ESB
	public String mobserviceproviderid; // MSPID
	public String subprodtype; // NEFT/RTGS/IMPS
	public String remittername; // Name of Remitter
	public String remittertype; // Entity/Person
	public IMPSReqTrace impsReqTrace;
	public String txnid;
	public String payermcc;
	public String ipAddress;
	public String port;
}
