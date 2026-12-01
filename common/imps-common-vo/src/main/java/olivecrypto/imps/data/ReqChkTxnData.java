package olivecrypto.imps.data;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.ReqChkTxn;

@Setter
@Getter
@NoArgsConstructor
public class ReqChkTxnData {
	public ReqChkTxn reqChkTxn;
	
	public olivecrypto.imps.udir.ReqChkTxn udirReqChkTxn;

	public IMPSReqTrace impsReqTrace;

	public Head head;

	public Txn txn;

	public Payer payer;

	public Payee payee;

	public String amountInPaisa;

	public String approvalNum;

	public String rrn;

	public ReqChkTxnData(ReqChkTxn reqChkTxn, IMPSReqTrace impsReqTrace) {
		this.reqChkTxn = reqChkTxn;
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(reqChkTxn.getHead());
		this.txn = IMPSDataUtil.getTxn(reqChkTxn.getTxn());
		if (reqChkTxn.getPayer() != null)
			this.payer = IMPSDataUtil.getPayer(reqChkTxn.getPayer());
		if (reqChkTxn.getPayee() != null) {
			this.payee = IMPSDataUtil.getPayee(reqChkTxn.getPayee());
			this.amountInPaisa = IMPSDataUtil.toPaisa(this.payee.amountValue);
		}
	}

	public IMPSReqTrace getImpsReqTrace() {
		return impsReqTrace;
	}

	public void setImpsReqTrace(IMPSReqTrace impsReqTrace) {
		this.impsReqTrace = impsReqTrace;
	}
	
	public ReqChkTxnData(olivecrypto.imps.udir.ReqChkTxn udirReqChkTxn, IMPSReqTrace impsReqTrace) {
		this.udirReqChkTxn = udirReqChkTxn;
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(udirReqChkTxn.getHead());
		this.txn = IMPSDataUtil.getTxn(udirReqChkTxn.getTxn());
		if (udirReqChkTxn.getPayer() != null)
			this.payer = IMPSDataUtil.getPayer(udirReqChkTxn.getPayer());
		if (udirReqChkTxn.getPayee() != null) {
			this.payee = IMPSDataUtil.getPayeeudir(udirReqChkTxn.getPayee());
			this.amountInPaisa = IMPSDataUtil.toPaisa(this.payee.amountValue);
		}
	}
}
