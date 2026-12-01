package olivecrypto.imps.reqpay;

import java.util.List;

import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.data.Txn;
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
import olivecrypto.imps.msg.RespPay;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.udir.UdirVo;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
import olivecrypto.imps.util.Util;

@Slf4j
public class RespPayCreditBuilder {

	private  RespPay resp= new RespPay();

	public static RespPayCreditBuilder create() {
		return new RespPayCreditBuilder();
	}

	public RespPayCreditBuilder withHead(String msgId, String orgId) {
		HeadType headtype = new HeadType();
		headtype.setVer(MessageUtil.HEAD_VER);
		headtype.setTs(DateUtil.getDate().toString());
		headtype.setOrgId(orgId);
		headtype.setMsgId(msgId);
		headtype.setProdType(MessageUtil.HEAD_PRODTYPE);
		resp.setHead(headtype);
		return this;
	}

	public RespPayCreditBuilder withTxn(Txn txn, String orgTs) {
		PayTrans payTrans = new PayTrans();
		payTrans.setId(txn.getId());
		payTrans.setNote(olivecrypto.imps.util.StringUtils.isBlank(txn.getNote())?"IMPS":txn.getNote());
		payTrans.setCustRef(txn.getCustRef());
		payTrans.setRefId(txn.getRefId());
		payTrans.setRefUrl(MessageUtil.TXN_REFURL);
		payTrans.setTs(DateUtil.getDate().toString());
		if(PayConstant.AUTOUPDATE.name().equals(txn.getType()) || PayConstant.DISPUTE.name().equals(txn.getType())) {
			txn.setTs(orgTs);
		}
		String refcategory = MessageUtil.TXN_REFCATEGORY;
		if(txn.getRefCategory()!=null) {
			refcategory = txn.getRefCategory();
		}
		payTrans.setRefCategory(refcategory);
		payTrans.setType(PayConstant.valueOf(txn.getType()));
		payTrans.setSubType(TxnSubType.valueOf(txn.getSubType()));
		payTrans.setPurpose(txn.getPurpose() != null ? txn.getPurpose() : MessageUtil.TXN_PURPOSE);
		payTrans.setInitiationMode(txn.getInitiationMode()!=null?txn.getInitiationMode():MessageUtil.TXN_INITIATIONMODE);
		if (null != txn.getOrgRrn())
			payTrans.setOrgRrn(txn.getOrgRrn());
		if (txn.getOrgTxnAmt() != null)
			payTrans.setOrgTxnAmt(txn.getOrgTxnAmt());
		if(txn.getTs()!=null)
			payTrans.setTs(txn.getTs());
		resp.setTxn(payTrans);
		return this;
	}

	public RespPayCreditBuilder withResp(ReqPayData data, String errorcode) {
		var beneName = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME) ;
		beneName = beneName != null ? beneName : null;
		var acNum = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEACCOUNT);
		RespPay.Resp resp1 = new RespPay.Resp();
		resp1.setReqMsgId(data.head.msgId);
		Ref ref = new Ref();
		if (acNum != null) {
			ref.setAcNum(acNum);
		}
		if ("00".equals(errorcode)) {
			resp1.setResult(ResultType.SUCCESS);
			ref.setRespCode(ResultCode.APPROVED);
			ref.setApprovalNum(Util.generateRandomString(6));
			ref.setSettAmount(data.getPayee().getAmountValue());
		} else if (ResultCode.ISSUER_INOPERATIVE.equals(errorcode)) {
			resp1.setResult(ResultType.DEEMED);
			ref.setRespCode(errorcode);
			resp1.setErrCode(errorcode);
			ref.setSettAmount("0.00");
		} else {
			resp1.setResult(ResultType.FAILURE);
			ref.setRespCode(errorcode);
			resp1.setErrCode(errorcode);
			ref.setSettAmount("0.00");
		}
		List<Ref> listRef = resp1.getRef();
		if (data.getPayee().acAddrType.equals(AddressType.MOBILE.name())) {
			ref.setIFSC(data.getPayee().mmid);
			ref.setAddr(data.getPayee().mobileNum + "@" + ref.getIFSC() + ".mmid.npci");
			
		} else {
			ref.setIFSC(data.payee.getAcifsc());
			ref.setAcNum(data.payee.getAcnum());
			ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
		}
		if (StringUtils.hasText((String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE))) {
			ref.setAccType(ListedAccountType
					.valueOf((String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE)));
		} else {
			ref.setAccType(ListedAccountType.SAVINGS);
		}
		ref.setCode(MessageUtil.PAYEES_CODE);
		if(beneName != null) {
			ref.setRegName(beneName != null ? beneName : "Axis");
		}
		ref.setSeqNum(data.getPayee().getSeqNum());
		ref.setSettCurrency(data.getPayee().getAmountCurr());
		ref.setType(RefType.PAYEE);
		
		listRef.add(ref);
		resp.setResp(resp1);
		return this;
	}
	
	public RespPayCreditBuilder withReversalResp(ReqPayData data, String rc) {
		RespPay.Resp resp1 = new RespPay.Resp();
		resp1.setReqMsgId(data.head.msgId);
		Ref ref = new Ref();
		var settAmt = data.getPayee().getAmountValue();
		if ("00".equals(rc)) {
			resp1.setResult(ResultType.SUCCESS);
			ref.setApprovalNum(Util.generateRandomString(6));
			ref.setSettAmount(settAmt);
		} else if (!"00".equals(rc)) {
			ref.setRespCode("UR");
			resp1.setResult(ResultType.FAILURE);
			ref.setSettAmount("0.00");
		} else {
			resp1.setResult(ResultType.FAILURE);
			ref.setRespCode("UP");
			ref.setSettAmount("0.00");
		}
		var accType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);
		if (data.getPayee().acAddrType.equals(AddressType.MOBILE.name())) {
			ref.setIFSC(data.getPayee().mmid);
			ref.setAddr(data.getPayee().mobileNum + "@" + ref.getIFSC() + ".mmid.npci");
			
		} else {
			ref.setIFSC(data.payee.getAcifsc());
			ref.setAcNum(data.payee.getAcnum());
			ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
		}
		if (accType != null) {
			ref.setAccType(ListedAccountType.valueOf(accType));
		} else {
			ref.setAccType(ListedAccountType.SAVINGS);
		}
		if (PayConstant.AUTOUPDATE.name().equalsIgnoreCase(data.getTxn().getType()) || PayConstant.DISPUTE.name().equalsIgnoreCase(data.getTxn().getType())){
			        if ("00".equals(rc)) {
			          ref.setAdjFlag(AdjFlagType.RRC);
			          ref.setAdjCode("501");
			        } else if (!"00".equals(rc)) {
			          ref.setAdjFlag(AdjFlagType.RRC);
			          ref.setAdjCode("502");
			        } 
		 }
		ref.setCode("0000");
		var orgAmt = data.getPayer().getAmountValue();
		ref.setOrgAmount(orgAmt);
		ref.setSeqNum("0");
		ref.setSeqNum(data.getPayee().getSeqNum());
		var settCurr = data.getPayee().getAmountCurr();
		ref.setSettCurrency(settCurr);
		ref.setType(RefType.PAYER);
		
		resp1.getRef().add(ref);
		resp.setResp(resp1);
		return this;
	}

	public RespPayCreditBuilder withAutoReversalResp(ReqPayData data, String rc, UdirVo vo) {
		RespPay.Resp resp1 = new RespPay.Resp();
		resp1.setReqMsgId(data.head.msgId);
		Ref ref = new Ref();
		var settAmt = data.getPayee().getAmountValue();
		ref.setSettAmount(vo.description.equalsIgnoreCase("SUCCESS") ? settAmt : "0.00");
		ref.setAdjFlag(AdjFlagType.valueOf(vo.adjFlag));
		ref.setAdjCode(vo.adjCode);
		ref.setRespCode(vo.respCode);
		ref.setApprovalNum(vo.description.equalsIgnoreCase("SUCCESS") ? Util.generateRandomString(6) : null);
		resp1.setResult(vo.description.equalsIgnoreCase("SUCCESS") ? ResultType.SUCCESS : ResultType.FAILURE);
		
		var accType = (String) data.impsReqTrace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);
		if (data.getPayee().acAddrType.equals(AddressType.MOBILE.name())) {
			ref.setIFSC(data.getPayee().mmid);
			ref.setAddr(data.getPayee().mobileNum + "@" + ref.getIFSC() + ".mmid.npci");
			
		} else {
			ref.setIFSC(data.payee.getAcifsc());
			ref.setAcNum(data.payee.getAcnum());
			ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
		}
		if (accType != null) {
			ref.setAccType(ListedAccountType.valueOf(accType));
		} else {
			ref.setAccType(ListedAccountType.SAVINGS);
		}
		ref.setCode("0000");
		var orgAmt = data.getPayer().getAmountValue();
		if (data.payee.getName() != null)
	        ref.setRegName(data.payee.getName());
		ref.setOrgAmount(orgAmt);
		ref.setSeqNum("0");
		ref.setSeqNum(data.getPayee().getSeqNum());
		var settCurr = data.getPayee().getAmountCurr();
		ref.setSettCurrency(settCurr);
		ref.setType(RefType.PAYER);
		
		resp1.getRef().add(ref);
		resp.setResp(resp1);
		return this;
	}
	public static String getAccountDetails(List<AccountType.Detail> details, AccountDetailType accountDetailType) {
		for (AccountType.Detail detail : details) {
			if (detail.getName().equals(accountDetailType))
				return detail.getValue();
		}
		return null;
	}

	public RespPay build() throws olivecrypto.imps.msg.builder.MessageBuilderException {
		if (resp.getHead() == null || resp.getTxn() == null || resp.getResp() == null
				|| resp.getResp().getRef() == null) {
			print(resp);
			throw new MessageBuilderException("Unable to create RespPay Credit. Invalid Request prepared");
		}
		if (resp.getResp().getResult() == ResultType.SUCCESS && (resp.getResp().getErrCode() != null
				|| "0.00".equals(((Ref) resp.getResp().getRef().get(0)).getSettAmount())
				|| ((Ref) resp.getResp().getRef().get(0)).getApprovalNum() == null)) {
			print(resp);
			throw new MessageBuilderException("Unable to create RespPay Credit. Success case Inavaid Data present");
		}
		if (!resp.getTxn().getType().equals(PayConstant.DISPUTE) && (resp.getResp().getResult() == ResultType.FAILURE && (resp.getResp().getErrCode() == null
				|| !"0.00".equals(((Ref) resp.getResp().getRef().get(0)).getSettAmount())))) {
			print(resp);
			throw new MessageBuilderException("Unable to create RespPay Credit. Failure case Inavaid Data present");
		}
		if (!"2.0".equals(resp.getHead().getVer()) && (((Ref) resp.getResp().getRef().get(0)).getAcNum() == null
				|| ((Ref) resp.getResp().getRef().get(0)).getAccType() == null
				|| ((Ref) resp.getResp().getRef().get(0)).getIFSC() == null
				|| ((Ref) resp.getResp().getRef().get(0)).getCode() == null)) {
			print(resp);
			throw new MessageBuilderException("Unable to create RespPay Credit. 2.0 tags missing");
		}
		return resp;
	}

	private void print(RespPay resp) {
		log.info("Unable to create RespPay Credit : {}", Log.toJson(resp));
	}
}
