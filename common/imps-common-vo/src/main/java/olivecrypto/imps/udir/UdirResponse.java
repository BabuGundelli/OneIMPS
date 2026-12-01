package olivecrypto.imps.udir;
 
import lombok.Getter;
import lombok.Setter;
 
@Setter
@Getter
public class UdirResponse {
	private String code;
	private String result;
	private String request_id;
	private String rrn;
	private String txndate;
	private String respadjflag;
	private String respadjcode;
	private String respadjamount;
	private String crn;
	private String adjremarks;
	private String txnid;
	private String ackflag;
}
