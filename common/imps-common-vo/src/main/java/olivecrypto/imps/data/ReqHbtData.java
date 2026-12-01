package olivecrypto.imps.data;

import lombok.Getter;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.ReqHbt;

@Setter
@Getter
public class ReqHbtData {
	public ReqHbt reqHbt;

	public IMPSReqTrace impsReqTrace;

	public Head head;

	public Txn txn;

	public HbtMsg hbtMsg;

	public ReqHbtData() {
	}

	public ReqHbtData(ReqHbt reqHbt) {
		this.reqHbt = reqHbt;
		this.impsReqTrace = new IMPSReqTrace(reqHbt.getTxn().getId(), "ReqHbt");
		this.head = IMPSDataUtil.getHead(reqHbt.getHead());
		this.txn = IMPSDataUtil.getTxn(reqHbt.getTxn());
		this.hbtMsg = IMPSDataUtil.getHbtMsg(reqHbt);
	}
}
