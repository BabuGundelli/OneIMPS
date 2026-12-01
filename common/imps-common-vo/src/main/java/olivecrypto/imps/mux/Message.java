package olivecrypto.imps.mux;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class Message<T> {
	private String key;
	private T payLoad;
	private String rc;
	private String desc;
	private String data;
	public Object resp;
	public String code;
	public String result;
	public String request_id;
	public String rrn; 
	public String txndate;
	public String respadjflag;
	public String respadjcode;
	public String respadjamount;
	public String crn;
	public String benename;
	public Message(String key, T payLoad) {
		this.key = key;
		this.payLoad = payLoad;
	}

	public String getKey() {
		return this.key;
	}
}
