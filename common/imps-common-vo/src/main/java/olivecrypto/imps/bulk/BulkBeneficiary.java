package olivecrypto.imps.bulk;

 
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
 
@Setter
@Getter
@NoArgsConstructor
public class BulkBeneficiary {
 
	@NotNull(message = "type is Mandatory in the Request")
	public String txnType; // P2A or P2P
	public String accntType;
	public String beneAccntNum;
	public String beneIfsc;
	public String beneMobileNumber;
	public String beneMmid;
	public String beneName;
	@NotNull(message = "amount is Mandatory in the Request")
	public String amount;
	public String remarks;
	public String requestId;
 
	// populated by BulkPayController before dispatch to outward-fin (TSD 4.1.1 Payee.seqNum / payeeTxnId)
	// payeeRef (childRrn) is NOT generated here - it requires the NPCI STAN sequence owned by outward-fin
	public Integer seqNum;
	public String childTxnId;
	public String childRrn;
    private String childRequestId;

	public String onUsOffUs;
	
	public String response;
	public String description;
	public String status;
}
 
 