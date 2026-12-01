package olivecrypto.imps.data;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.msg.ReqPay;

@Setter
@Getter
@NoArgsConstructor
public class ReqPayData {
	public ReqPay reqPay;

	public IMPSReqTrace impsReqTrace;

	public Object tranLog;

	public Head head;

	public Txn txn;

	public Payer payer;

	public Payee payee;
	
	public List<Payee> payees;

	public String rrn;

	public String amountInPaisa;

	public String approvalNum;

	public String localHostAddress;

	public String debitPoolAccount;

	public String creditPoolAccount;

	public Object bankCustomerAccounts;

	public String remitterBank;

	public String benificiaryBank;

	public ReqPayData(ReqPay reqPay, IMPSReqTrace impsReqTrace) {
		this.reqPay = reqPay;
		this.impsReqTrace = impsReqTrace;
		this.head = IMPSDataUtil.getHead(reqPay.getHead());
		this.txn = IMPSDataUtil.getTxn(reqPay.getTxn());
		this.impsReqTrace.setCustRefId(this.txn.custRef);
		if (reqPay.getPayer() != null) {
			this.payer = IMPSDataUtil.getPayer(reqPay.getPayer());
			this.amountInPaisa = IMPSDataUtil.toPaisa(this.payer.amountValue);
		}
		if (reqPay.getPayees() != null && !reqPay.getPayees().getPayee().isEmpty()) {
			this.payee = IMPSDataUtil.getPayee(reqPay.getPayees().getPayee().get(0));
			this.amountInPaisa = IMPSDataUtil.toPaisa(this.payee.amountValue);
		}
		this.impsReqTrace.setInitPurpose(this.txn.initiationMode + "-" + this.txn.initiationMode);
		this.localHostAddress = IMPSDataUtil.getLocalHostAddress();
	}
}
