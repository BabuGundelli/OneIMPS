//package com.olivecrypto.imps.xmlRespBuilder;
//
//import java.util.List;
//
//import org.jpos.iso.ISOMsg;
//import org.npci.upi.schema.AccountDetailType;
//import org.npci.upi.schema.AccountType.Detail;
//import org.npci.upi.schema.AddressType;
//import org.npci.upi.schema.HeadType;
//import org.npci.upi.schema.ListedAccountType;
//import org.npci.upi.schema.PayConstant;
//import org.npci.upi.schema.PayTrans;
//import org.npci.upi.schema.Ref;
//import org.npci.upi.schema.RefType;
//import org.npci.upi.schema.ReqPay;
//import org.npci.upi.schema.RespPay;
//import org.npci.upi.schema.RespPay.Resp;
//import org.npci.upi.schema.ResultType;
//import org.npci.upi.schema.TxnSubType;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.env.Environment;
//
//
//import olivecrypto.imps.iso2xml.tags.SimpleTLV;
//import olivecrypto.imps.util.DateUtil;
//import olivecrypto.imps.util.Util;
//import olivecrypto.imps.xml.builder.MessageBuilderException;
//import olivecrypto.imps.xml.util.MessageUtil;
//
//public class RespPayCreditBuilder {
//
////	@Value("${orgId:109211}")
////	private String orgId;
//	
//	@Autowired
//	Environment env;
//	
//	private static RespPay resp;
//
//	public static RespPayCreditBuilder create() {
//		resp = new RespPay();
//		return new RespPayCreditBuilder();
//	}
//
//	public RespPayCreditBuilder withHead(ISOMsg isoMsg,String bankCode, String orgId) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		//head.setOrgId(isoMsg.getString(32));
////		if(orgId==null || orgId == "") {
////			orgId = env.getProperty("orgId", "109211");
////		}
////		head.setOrgId(orgId);
//		System.out.println("orgId : "+orgId);
//	//	head.setOrgId("109211");
//		head.setOrgId(orgId);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		resp.setHead(head);
//		return this;
//	}
//
//	public RespPayCreditBuilder withTxn(ISOMsg msg, SimpleTLV tlv, ReqPay reqPay) {
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(reqPay.getTxn().getId());
//		payTrans.setNote(tlv.getStringValue("051") != null ? tlv.getStringValue("051") : reqPay.getTxn().getNote());
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl(MessageUtil.TXN_REFURL);
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CREDIT);
//		payTrans.setSubType(TxnSubType.PAY);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(reqPay.getTxn().getInitiationMode());
//		
//		resp.setTxn(payTrans);
//		return this;
//	}
//
//
//
//	public RespPayCreditBuilder withResp(ReqPay reqPay, ISOMsg msg,String beneName, String beneacnum) {
//		Resp resp1 = new Resp();
//		resp1.setReqMsgId(reqPay.getHead().getMsgId());
//		String approvalNum = Util.generateRandomString(6);
//		Ref ref = new Ref();
//		String settAmt = reqPay.getPayees().getPayee().get(0).getAmount().getValue();
//		if ("00".equals(msg.getString("39"))) {
//			resp1.setResult(ResultType.SUCCESS);
//			ref.setRespCode("00");
//			if(beneacnum.length()==10&&(beneacnum.startsWith("0")||beneacnum.startsWith("5")))//for citi bank
//			{
//				if (msg.hasField(130))
//					ref.setApprovalNum(msg.getString(130));
//				else
//					ref.setApprovalNum(approvalNum);
//			}else {
//			ref.setApprovalNum(approvalNum);
//			}
//			ref.setSettAmount(settAmt);
//
//		} else if("91".equals(msg.getString("39"))) {
//			resp1.setResult(ResultType.DEEMED);
//			ref.setRespCode(msg.getString("39"));
//			resp1.setErrCode(msg.getString("39"));
//			ref.setSettAmount("0.00");
//		}
//		else {
//			resp1.setResult(ResultType.FAILURE);
//			ref.setRespCode("52".equals(msg.getString("39"))?"12":msg.getString("39"));
//			resp1.setErrCode("52".equals(msg.getString("39"))?"12":msg.getString("39"));
//			ref.setSettAmount("0.00");
//		}
//		List<Ref> listRef = resp1.getRef();
//		AddressType ac = reqPay.getPayees().getPayee().get(0).getAc().getAddrType();
//		List<Detail> detail = reqPay.getPayees().getPayee().get(0).getAc().getDetail();
//		if (ac.equals(AddressType.MOBILE)) {
//			ref.setAcNum(beneacnum);
//			String mobNum = getAccountDetails(detail, AccountDetailType.MOBNUM);
//			String mmid = getAccountDetails(detail, AccountDetailType.MMID);
//			ref.setIFSC(mmid);
//			ref.setAddr(mobNum + "@" + ref.getIFSC() + ".mmid.npci");
//			
//		} else {
//			String acno = getAccountDetails(detail, AccountDetailType.ACNUM);
//			ref.setAcNum(acno);
//			String ifsc = getAccountDetails(detail, AccountDetailType.IFSC);
//			ref.setIFSC(ifsc);
//			ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
//		}
//
//		//Code Changed By Mounika as per Jira - 4576
//		if(msg.hasField(128))
//		ref.setAccType(ListedAccountType.valueOf(msg.getString(128)));
//		else
//		ref.setAccType(ListedAccountType.SAVINGS);
//		//Code Ended for Jira - 4576
//		
//		//THIS IS COMMENTED BY VIRAT FOR ISO to XML CERTIFICATION. NEED TO CROSS CHECK
//		//ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
//		
//		ref.setCode("0000");
//		ref.setRegName(beneName);
//		ref.setSeqNum(reqPay.getPayees().getPayee().get(0).getSeqNum());
//		String settCurr = reqPay.getPayees().getPayee().get(0).getAmount().getCurr();
//		ref.setSettCurrency(settCurr);
//		ref.setType(RefType.PAYEE);
//
//		listRef.add(ref);
//		resp.setResp(resp1);
//		
//		return this;
//	}
//
//	public static String getAccountDetails(List<Detail> details, AccountDetailType accountDetailType) {
//		for (Detail detail : details) {
//			if (detail.getName().equals(accountDetailType)) {
//				return detail.getValue();
//			}
//		}
//		return null;
//	}
//	
//
//	public RespPay build() throws MessageBuilderException {
//		if (resp.getHead() == null || resp.getTxn() == null || resp.getResp() == null
//				|| resp.getResp().getRef() == null) {
//			print(resp);
//			throw new MessageBuilderException("Unable to create RespPay Credit. Invalid Request prepared");
//		} else if (resp.getResp().getResult() == ResultType.SUCCESS
//				&& (resp.getResp().getErrCode() != null || "0.00".equals(resp.getResp().getRef().get(0).getSettAmount())
//						|| resp.getResp().getRef().get(0).getApprovalNum() == null)) {
//			print(resp);
//			throw new MessageBuilderException("Unable to create RespPay Credit. Success case Inavaid Data present");
//		} else if (resp.getResp().getResult() == ResultType.FAILURE && (resp.getResp().getErrCode() == null
//				|| !"0.00".equals(resp.getResp().getRef().get(0).getSettAmount()))) {
//			print(resp);
//			throw new MessageBuilderException("Unable to create RespPay Credit. Failure case Inavaid Data present");
//		} else if (!"2.0".equals(resp.getHead().getVer()) && (resp.getResp().getRef().get(0).getAcNum() == null
//				|| resp.getResp().getRef().get(0).getAccType() == null
//				|| resp.getResp().getRef().get(0).getIFSC() == null
//				|| resp.getResp().getRef().get(0).getCode() == null)) {
//			print(resp);
//			throw new MessageBuilderException("Unable to create RespPay Credit. 2.0 tags missing");
//		}
//		return resp;
//	}
//
//	private void print(RespPay resp) {
//		//System.out.println(Log.toJaxbXml(resp));
//
//	}
//
//}




