package olivecrypto.imps.data;

import lombok.Getter;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.RespPay;

@Setter
@Getter
public class RespPayData {
	public String cbsRc;

	public String npciRc;

	public RespPay respPay;

	public Head head;

	public Txn txn;

	public Payer payer;

	public Payee payee;

	public Resp resp;

	public IMPSReqTrace impsReqTrace;

	public String irc;

	public String upirc;

	public RespPayData() {
	}

	public RespPayData(RespPay respPay, IMPSReqTrace impsReqTrace) {
		this.respPay = respPay;
		this.head = IMPSDataUtil.getHead(respPay.getHead());
		this.txn = IMPSDataUtil.getTxn(respPay.getTxn());
		this.resp = IMPSDataUtil.getResp(respPay.getResp());
		this.impsReqTrace = impsReqTrace;
	}

	public RespPayData(ReqPayData reqPayData) {
		this.head = reqPayData.head;
		this.txn = reqPayData.txn;
		this.payer = reqPayData.payer;
		this.payee = reqPayData.payee;
	}
}
