package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.RespBeneDetails;
@Setter
@Getter
@NoArgsConstructor
public class RespBeneDetailsData {
	
	public Head head;

	public Txn txn;

	public RespBeneDetails respBeneDetails;

	public String resp;

	public String respErrorCode;

	public String respBeneName;

	public IMPSReqTrace impsReqTrace;

	public RespBeneDetailsData(RespBeneDetails respBene, IMPSReqTrace impsReqTrace) {
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(respBene.getHead());
		this.txn = IMPSDataUtil.getTxn(respBene.getTxn());
		if (respBene.getResp().getBeneName() != null)
			this.resp = respBene.getResp().getResp();
		if (respBene.getResp().getBeneName() != null)
			this.respBeneName = respBene.getResp().getBeneName();
		if (respBene.getResp().getErrCode() != null)
			this.respErrorCode = respBene.getResp().getErrCode();
		this.respBeneDetails = respBene;
	}

	public RespBeneDetailsData(RespBeneDetails resp) {
		
	}
}
