package olivecrypto.imps.reqchktxn;

import java.util.List;

import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.AdjFlagType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.ListedAccountType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.Ref;
import olivecrypto.imps.msg.RefType;
import olivecrypto.imps.msg.RespChkTxn;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.Util;

public class RespChkTxnBuilder {
  private RespChkTxn respChkTxn = new RespChkTxn();
  
  public static RespChkTxnBuilder create() {
    return new RespChkTxnBuilder();
  }
  
  public RespChkTxnBuilder withHead(String msgId, String orgId) {
    HeadType head = new HeadType();
    head.setVer(MessageUtil.HEAD_VER);
    head.setTs(DateUtil.getDate().toString());
    head.setOrgId(orgId);
    head.setMsgId(msgId);
    head.setProdType(MessageUtil.HEAD_PRODTYPE);
    this.respChkTxn.setHead(head);
    return this;
  }
  
  public RespChkTxnBuilder withTxn(Txn txn) {
    PayTrans payTrans = new PayTrans();
    payTrans.setId(txn.getId());
    payTrans.setNote(txn.getNote());
    payTrans.setCustRef(txn.getCustRef());
    payTrans.setRefId(txn.getRefId());
    payTrans.setRefUrl(MessageUtil.TXN_REFURL);
    payTrans.setTs(txn.getTs());
    String type = txn.getType().toUpperCase();

	if (!(PayConstant.AUTOUPDATE.name().equalsIgnoreCase(type) || PayConstant.DISPUTE_STATUS_CHK.name().equalsIgnoreCase(type) || PayConstant.AUTO_UPDATE_STATUS_CHK.name().equalsIgnoreCase(type)))
		payTrans.setRefCategory("00");
    payTrans.setType(PayConstant.valueOf(txn.getType()));
    payTrans.setPurpose(txn.getPurpose() != null ? txn.getPurpose() : MessageUtil.TXN_PURPOSE);
    payTrans.setInitiationMode(txn.getInitiationMode());
    payTrans.setSubType(TxnSubType.valueOf(txn.getSubType()));
    if(txn.getOrgTxnDate() != null) {
    	payTrans.setOrgTxnDate(txn.getOrgTxnDate());
    }
    if(txn.getAcquirerId()!=null) {
    	payTrans.setAcquirerId(txn.getAcquirerId());
    }
    if (txn.getOrgRrn()!=null)
      payTrans.setOrgRrn(txn.getOrgRrn()); 
    payTrans.setOrgTxnId(txn.getOrgTxnId());
    if (null != txn.getOrgMsgId())
      payTrans.setOrgMsgId(txn.getOrgMsgId()); 
    this.respChkTxn.setTxn(payTrans);
    return this;
  }
  
  public RespChkTxnBuilder withResp(ReqChkTxnData data,String errorCode) throws MessageBuilderException {
	  	TranLog tranLog = (TranLog)data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
		var beneName = tranLog.getBenename();
		var accType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);
	    RespChkTxn.Resp resp = new RespChkTxn.Resp();
	    resp.setReqMsgId(data.head.msgId);
	    var approvalNum = Util.generateRandomString(6);
	    Ref ref = new Ref();
	    if (ResultCode.TXN_SUCESS.equals(errorCode)) {
	        resp.setResult(ResultType.SUCCESS.name());
	        ref.setRespCode(ResultCode.APPROVED);
	        ref.setApprovalNum(approvalNum);
	        ref.setSettAmount(data.getPayee().getAmountValue());
	    } else {
	        resp.setResult(ResultType.FAILURE.name());
	        ref.setRespCode(errorCode);
	        resp.setErrCode(errorCode);
	        ref.setSettAmount("0.00");
	    }
		if (AddressType.MOBILE.name().equals(data.payee.acAddrType)) {
			ref.setAcNum(tranLog.getBeneaccountnumber());
			ref.setIFSC(data.payee.mmid);
			ref.setAddr(data.payee.mobileNum + "@" + ref.getIFSC() + ".mmid.npci");
		} else {
			ref.setAcNum(data.payee.acnum);
			ref.setIFSC(data.payee.acifsc);
			ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
		}

		if (accType != null) {
			ref.setAccType(ListedAccountType.valueOf(accType));
		} else {
			ref.setAccType(ListedAccountType.SAVINGS);
		}
	    ref.setCode(MessageUtil.PAYEES_CODE);
		ref.setOrgAmount(data.payer.amountValue);
	    ref.setRegName(beneName);
	    ref.setSeqNum("0");
	    ref.setSeqNum(data.getPayee().getSeqNum());
	    ref.setSettCurrency(data.payee.amountCurr);
	    ref.setType(RefType.PAYEE);
	    resp.getRef().add(ref);
	    this.respChkTxn.setResp(resp);
	    return this;
  }
  
  public RespChkTxnBuilder withUdirResp(ReqChkTxnData data,String errorCode, UdirVo vo) throws MessageBuilderException {
	  	TranLog tranLog = (TranLog)data.impsReqTrace.contextMap.get(ReqTraceFields.TRANLOG);
//		String beneName = tranLog.getBenename();
		var acNum = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
		var accType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);
	    RespChkTxn.Resp resp = new RespChkTxn.Resp();
	    resp.setReqMsgId(data.head.msgId);
	    var approvalNum = Util.generateRandomString(6);
	    Ref ref = new Ref();
	    var settAmt = data.getPayee().getAmountValue();
		ref.setAdjCode(vo.adjCode);
		resp.setResult(vo.description);
		ref.setRespCode(vo.respCode);
		if (vo.adjFlag == null || vo.adjFlag.trim().isEmpty()) {
		    ref.setAdjFlag(AdjFlagType.BLANK);
		} else {
		    ref.setAdjFlag(AdjFlagType.valueOf(vo.adjFlag));
		}
		ref.setApprovalNum(ReqTraceFields.SUCCESS.equalsIgnoreCase(vo.description) ? approvalNum : null);
		ref.setSettAmount(ReqTraceFields.SUCCESS.equalsIgnoreCase(vo.description) ? settAmt : "0.00");
		if (ReqTraceFields.FAILURE.equalsIgnoreCase(vo.description))
	        resp.setErrCode(vo.respCode);
		ref.setAcNum(acNum);
		if (AddressType.MOBILE.name().equals(data.payee.acAddrType)) {
			ref.setAcNum(tranLog.getBeneaccountnumber());
			ref.setIFSC(data.payee.mmid);
			ref.setAddr(data.payee.mobileNum + "@" + ref.getIFSC() + ".mmid.npci");
		} else {
			ref.setAcNum(data.payee.acnum);
			if (!ResultCode.NRE_ACCOUNT.equalsIgnoreCase(vo.cbsrc) || "OnlineCredit".equalsIgnoreCase(vo.description))
		          ref.setAcNum(data.payee.acnum); 
			ref.setIFSC(data.payee.acifsc);
			ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
		}
		if (accType != null) {
			ref.setAccType(ListedAccountType.valueOf(accType));
		} else {
			ref.setAccType(ListedAccountType.SAVINGS);
		}
	    ref.setCode(MessageUtil.PAYEES_CODE);
		ref.setOrgAmount(data.payer.amountValue);
	    ref.setRegName(data.getPayee().getName());
	    ref.setSeqNum("0");
	    ref.setSeqNum(data.getPayee().getSeqNum());
	    ref.setSettCurrency(data.payee.amountCurr);
	    ref.setType(RefType.PAYEE);
	    resp.getRef().add(ref);
	    this.respChkTxn.setResp(resp);
	    return this;
}
  
  public static String getAccountDetails(List<AccountType.Detail> details, AccountDetailType accountDetailType) {
    for (AccountType.Detail detail : details) {
      if (detail.getName().equals(accountDetailType))
        return detail.getValue(); 
    } 
    return null;
  }
  
  public RespChkTxn build() throws MessageBuilderException {
    if (this.respChkTxn.getTxn() == null || this.respChkTxn.getTxn().getType() == null || this.respChkTxn.getResp() == null || this.respChkTxn.getHead() == null) {
      print(this.respChkTxn);
      throw new MessageBuilderException("Unable to create RespChkTxn. Verify all the inputs required.");
    } 
    if (ReqTraceFields.SUCCESS.equals( this.respChkTxn.getResp().getResult()) && this.respChkTxn.getResp().getRef().isEmpty()) {
      print(this.respChkTxn);
      throw new MessageBuilderException("Unable to create RespChkTxn. Ref tags not present Verify all the inputs required.");
    } 
    return this.respChkTxn;
  }
  
  private void print(RespChkTxn req) {}
}
