package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.RespListAccPvd;

@Setter
@Getter
@NoArgsConstructor
public class RespListAccPvdData {
	public RespListAccPvd respListAccPvd;

	public Head head;

	public Txn txn;

	public RespAccPvdListData respAccPvdListData;

	public IMPSReqTrace impsReqTrace;

	public RespListAccPvdData(RespListAccPvd resp, IMPSReqTrace impsReqTrace) {
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(resp.getHead());
		this.txn = IMPSDataUtil.getTxn(resp.getTxn());
		this.respListAccPvd = resp;
		this.respAccPvdListData = IMPSDataUtil.getAccPvdList(resp);
	}
}
