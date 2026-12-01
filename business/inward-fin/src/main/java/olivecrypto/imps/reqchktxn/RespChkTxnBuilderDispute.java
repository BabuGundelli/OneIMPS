package olivecrypto.imps.reqchktxn;

import java.math.BigDecimal;

import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.AddressType;
import olivecrypto.imps.udir.HeadType;
import olivecrypto.imps.udir.Ref;
import olivecrypto.imps.udir.RespChkTxn;
import olivecrypto.imps.udir.RespChkTxn.Resp;
import olivecrypto.imps.udir.Txn;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.Util;

public class RespChkTxnBuilderDispute {

	private RespChkTxn respChkTxn = new RespChkTxn();

	public static RespChkTxnBuilderDispute create() {
		return new RespChkTxnBuilderDispute();
	}

	public RespChkTxnBuilderDispute withHead(String msgId, String orgId) {
		HeadType head = new HeadType();
		head.setVer(MessageUtil.HEAD_VER);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(orgId);
		head.setMsgId(msgId);
		head.setProdType(MessageUtil.HEAD_PRODTYPE);
		this.respChkTxn.setHead(head);
		return this;
	}

	public RespChkTxnBuilderDispute withTxn(ReqChkTxnData data) {
		Txn payTrans = new Txn();
		payTrans.setId(data.getTxn().getId());
		payTrans.setRefUrl(MessageUtil.TXN_REFURL);
		payTrans.setTs(DateUtil.getDate().toString());
		payTrans.setType(data.getTxn().getType());
		payTrans.setNote(data.getTxn().note);
		//payTrans.setAcquirerId(this.respChkTxn.getHead().getOrgId());
		payTrans.setSubType(data.getTxn().getSubType());
		if (null != data.getTxn().getOrgRrn())
			payTrans.setOrgRrn(data.getTxn().getOrgRrn());
		if (data.getTxn().getOrgTxnAmt() != null)
			payTrans.setOrgTxnAmt(data.getTxn().getOrgTxnAmt());
		this.respChkTxn.setTxn(payTrans);
		return this;
	}

	public RespChkTxnBuilderDispute withResp(ReqChkTxnData data,String rc) throws MessageBuilderException {
		Resp res = new Resp();
		res.setReqMsgId(data.getHead().getMsgId());
		Ref ref = new Ref();
		var approvalNum = Util.generateRandomString(6);
		var settAmt = data.getPayee().amountValue;
		UdirVo vo = (UdirVo) data.impsReqTrace.contextMap.get(ReqTraceFields.UDIR_VO);
		if ("00".equals(rc)) {
			res.setResult(vo.description);
			ref.setApprovalNum(approvalNum);
			ref.setSettAmount(settAmt);
		} else if (!"00".equals(rc)) {
			ref.setRespCode(vo.respCode);
			res.setResult(vo.description);
			ref.setSettAmount("0.00");
		} else {
			res.setResult(vo.description);
			ref.setRespCode("UP");
			ref.setSettAmount("0.00");
		}
		var ac = data.getPayee().getAcAddrType();
		if (AddressType.MOBILE.name().equals(ac)) {
			ref.setAccountNumber(data.getPayee().acnum);
			String mobNum = data.getPayee().getMobileNum();
			ref.setMobileNumber(mobNum);
			String mmid = data.getPayee().getMmid();
			ref.setIfscCode(mmid);
		} else {
			var acno = data.getPayee().getAcnum();
			ref.setAccountNumber(acno);
			var ifsc = data.getPayee().getAcifsc();
			ref.setIfscCode(ifsc);
		}
		var orgAmt = data.getPayer().getAmountValue();
		ref.setAccType("SAVINGS");
		ref.setOrgTxnAmt(new BigDecimal(orgAmt));
		var settCurr = data.getPayee().getAmountCurr();
		ref.setSettCurrency(settCurr);
		ref.setType("PAYEE");
		if ("AUTOUPDATE".equalsIgnoreCase(data.getTxn().getType())
				|| "DISPUTE".equalsIgnoreCase(data.getTxn().getType())) {
			if (!"91".equals(rc)) {
				ref.setAdjFlag(vo.adjFlag);
				ref.setAdjCode(vo.adjCode);
			}  else if ("91".equals(rc)) {
				ref.setAdjFlag("UR");
				ref.setAdjCode(" ");
			}
		}
		res.setTxnRespCode(rc);
		res.getRef().add(ref);
		this.respChkTxn.setResp(res);
		return this;
	}
	
	 public RespChkTxn build() throws MessageBuilderException {
		    if (this.respChkTxn.getTxn() == null || this.respChkTxn.getTxn().getType() == null || this.respChkTxn.getResp() == null || this.respChkTxn.getHead() == null) {
		      throw new MessageBuilderException("Unable to create RespChkTxn. Verify all the inputs required.");
		    } 
		    if ("SUCCESS" == this.respChkTxn.getResp().getResult() && this.respChkTxn.getResp().getRef().isEmpty()) {
		      throw new MessageBuilderException("Unable to create RespChkTxn. Ref tags not present Verify all the inputs required.");
		    } 
		    return this.respChkTxn;
		  }
}
