package olivecrypto.imps.p2A;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class P2AResponse {
	public String rrn;
	public String requestid;
	public String remitteraccno;
	public String beneficiaryName;
	public String status;
	public String txnId;
	public String remitterName;
	public String remitterIfsc;
	public String remitteractype;
	public String beneficiaryIfsc;
	public String beneficiaryActype;
	public String txnDate;
	public String rc;
	public String result;
	public String checkSum;
	public String ack = "N";
	
}