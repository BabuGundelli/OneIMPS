package olivecrypto.imps.bulk;
 
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
 
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BulkBeneficiaryResponse {
 
	public String requestId;
	public String childRrn;
    public String childTxnId;
	public String childRc;
	public String childResult;
	public String childErrCode;
	public String beneAccntNum;
	public String beneMobileNumber;
	public String beneName;
	public String failureReason;
	public String accntType;
	public String amount;
   
}
 