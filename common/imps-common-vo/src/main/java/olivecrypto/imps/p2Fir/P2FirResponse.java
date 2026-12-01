package olivecrypto.imps.p2Fir;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class P2FirResponse {

	public String rrn;
	public String requestid;
	public String remitteraccno;
	public String beneficiaryName;
	public String status;
	public String txnId;
	public String remitterName;
	public String remitterIfsc;
	public String remitterActype;
	public String beneficiaryIfsc;
	public String beneficiaryActype;
	public String txnDate;
	public String rc;
	public String result;
	public long checkSum;
	public String data;
	public String ack = "N";
}
