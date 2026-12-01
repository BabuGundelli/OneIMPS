package olivecrypto.imps.udir;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Result<T> {
	public String code;
	public String result;
	public T data;
	public String requestid;
	public String rrn;
	public String adjcode;
	public String adjflag;
	public String adjamount;
	public String adjremarks;
	public String crn;
	public String checksum;
	public String txnid;
}