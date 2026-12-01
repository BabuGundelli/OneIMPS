package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.ReqValAdd;
@Setter
@Getter
@NoArgsConstructor
public class ReqValAddData {
	public Head head;
	public Txn txn;
	public Payer payer;
	public Payee payee;
	public ReqValAdd reqValAdd;
	public IMPSReqTrace impsReqTrace;
	public Object apHandler;

	public ReqValAddData(ReqValAdd reqValAdd, IMPSReqTrace impsReqTrace) {
		this.reqValAdd = reqValAdd;
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(reqValAdd.getHead());
		this.txn = IMPSDataUtil.getTxn(reqValAdd.getTxn());
		this.payer = IMPSDataUtil.getPayer(reqValAdd.getPayer());
		this.payee = IMPSDataUtil.getPayee(reqValAdd.getPayee());
	}
}