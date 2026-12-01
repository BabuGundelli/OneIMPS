package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.RespChkTxn;

@Setter
@Getter
@NoArgsConstructor
public class RespChkTxnData {
	public Head head;

	public Txn txn;

	public RespChkTxn response;

	public IMPSReqTrace impsReqTrace;
	
	public Resp resp;

	public String tranHistory;

	public RespChkTxnData(RespChkTxn resp, IMPSReqTrace impsReqTrace) {
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(resp.getHead());
		this.txn = IMPSDataUtil.getTxn(resp.getTxn());
		this.resp = IMPSDataUtil.getChkTxnResp(resp.getResp());
		this.response = resp;
	}
}
