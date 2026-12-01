package olivecrypto.imps.bulk;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
 
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommonBulkPayResponse {
 
	public String requestId;
	public String parentRrn;
	public String parentTxnId;
	public String remitterAccntNum;
	public String remitterIfsc;
	public String remitterName;
	public String rc;
	public String result;
	public String ack;
	public List<BulkBeneficiaryResponse> beneficiaryDetails;
}
 