package olivecrypto.imps.udir;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UdirResult<T> {

	private String code;
	private String result;
	private T data;
	private String request_id;
	private String rrn;
	private String txndate;
	private String respadjflag;
	private String respadjcode;
	private String respadjamount;
	private String crn;
	private String adjremarks;
	private String txnid;
}
