package olivecrypto.imps.p2P;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class P2PResponse {
	
	public String txnId;
	public String remitterNmae;
	public String beneName;
	public String remitterMmid;
	public String remitterMobNum;
	public String remitteractype;
	public String beneMmid;
	public String beneMobNum;
	public String beneactype;
	public String rrn;
	public String txnDate;
	public String responseCode;
	public String result;
	public String requestId;
	public String checkSum;
	public String ack = "N";

}
