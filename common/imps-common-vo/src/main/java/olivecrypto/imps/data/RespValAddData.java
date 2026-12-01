package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.msg.RespValAdd;

@Setter
@Getter
@NoArgsConstructor
public class RespValAddData {

	public Head head;

	public Txn txn;

	public Payer payer;

	public Payee payee;

	public ReqValAdd reqValAdd;

	public RespTypeValAddrData resp;

	public IMPSReqTrace impsReqTrace;

	public RespValAdd respValAdd;

	public String respValAddxml;

	public String verifyedMerchant;

	public RespValAddData(RespValAdd resp, IMPSReqTrace impsReqTrace) {
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(resp.getHead());
		this.txn = IMPSDataUtil.getTxn(resp.getTxn());
		this.resp = IMPSDataUtil.getRespTypeVal(resp.getResp());
		this.respValAdd = resp;
	}

	public RespValAddData(RespValAdd resp) {

	}
}
