package olivecrypto.imps.udir;

import lombok.Data;

@Data
public class UdirReqRespBody {
	private String channelId;
	private String txnid;
	private String data;
	private String respData;
}
