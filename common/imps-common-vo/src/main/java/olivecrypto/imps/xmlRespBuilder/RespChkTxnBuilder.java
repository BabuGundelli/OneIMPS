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
//import org.npci.upi.schema.PayTrans;
//import org.npci.upi.schema.Ref;
//import org.npci.upi.schema.RefType;
//import org.npci.upi.schema.ReqChkTxn;
//import org.npci.upi.schema.RespChkTxn;
//
//import olivecrypto.imps.iso2xml.tags.SimpleTLV;
//import olivecrypto.imps.util.DateUtil;
//import olivecrypto.imps.util.Util;
//import olivecrypto.imps.xml.builder.MessageBuilderException;
//import olivecrypto.imps.xml.util.MessageUtil;
//
//public class RespChkTxnBuilder {
//
////	@Value("${orgId:109211}")
////	private String orgId;
//	
//	private RespChkTxn respChkTxn = new RespChkTxn();
//
//	public static RespChkTxnBuilder create() {
//		return new RespChkTxnBuilder();
//	}
//
//	public RespChkTxnBuilder withHead(ISOMsg isoMsg, String bankCode, String orgId) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		//head.setOrgId(isoMsg.getString(32));
//		head.setOrgId(orgId);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		respChkTxn.setHead(head);
//		return this;
//	}
//	
//	public RespChkTxnBuilder withTxn(ReqChkTxn reqPay, ISOMsg msg, SimpleTLV tlv) {
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(reqPay.getTxn().getId());
//		payTrans.setNote(tlv.getStringValue("051") != null ? tlv.getStringValue("051") : reqPay.getTxn().getNote());
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl(MessageUtil.TXN_REFURL);
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		//payTrans.setType(PayConstant.CHK_TXN);
//		payTrans.setType(reqPay.getTxn().getType());
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(reqPay.getTxn().getInitiationMode());
//		//payTrans.setSubType(TxnSubType.CREDIT);
//		payTrans.setSubType(reqPay.getTxn().getSubType());
//
//		if (null != reqPay.getTxn().getOrgRrn())
//			payTrans.setOrgRrn(reqPay.getTxn().getOrgRrn());
//
//		/*
//		 * OrgTxnDate is not required.....(For PNB Change)>..
//		 * */
////		payTrans.setOrgTxnDate(reqPay.getTxn().getOrgTxnDate());
//		payTrans.setOrgTxnId(reqPay.getTxn().getOrgTxnId());
//
//		if (null != reqPay.getTxn().getOrgMsgId())
//			payTrans.setOrgMsgId(reqPay.getTxn().getOrgMsgId());
//
//		respChkTxn.setTxn(payTrans);
//		return this;
//	}
//	
//	
//	
//	/**
//	 * Create Response and pass the Success or Failure
//	 * @param beneacno 
//	 * */
//	public RespChkTxnBuilder withResp(ReqChkTxn reqChkTxn, ISOMsg msg,String regName, String beneacno) {
//		org.npci.upi.schema.RespChkTxn.Resp resp = new org.npci.upi.schema.RespChkTxn.Resp();
//		resp.setReqMsgId(reqChkTxn.getHead().getMsgId());
//		Ref ref = new Ref();
//		String approvalNum = Util.generateRandomString(6);
//		String settAmt = reqChkTxn.getPayee().getAmount().getValue();
//		if ("00".equals(msg.getString("39"))) {
//			resp.setResult("SUCCESS");
//			ref.setRespCode("00");
//			if(beneacno.length()==10&&(beneacno.startsWith("0")||beneacno.startsWith("5")))//for citi bank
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
//		} else {
//			resp.setResult("FAILURE");
//			ref.setRespCode(msg.getString("39"));
//			resp.setErrCode(msg.getString("39"));
//			ref.setSettAmount("0.00");
//		}
//		List<Ref> listRef = resp.getRef();
//		AddressType ac = reqChkTxn.getPayee().getAc().getAddrType();
//		List<Detail> detail = reqChkTxn.getPayee().getAc().getDetail();
//		if (ac.equals(AddressType.MOBILE)) {
//			ref.setAcNum(beneacno);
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
//		//Code Changed By Mounika as per Jira - 4576
//		if(msg.hasField(128))
//		ref.setAccType(ListedAccountType.valueOf(msg.getString(128)));
//		else
//		ref.setAccType(ListedAccountType.SAVINGS);
//		//Code Ended for Jira - 4576
//		ref.setCode("0000");
//		String orgAmt = reqChkTxn.getPayer().getAmount().getValue();
//		ref.setOrgAmount(orgAmt);
//		ref.setRegName(regName);
//		//ref.setAddr(ref.getAcNum() + "@" + ref.getIFSC() + ".ifsc.npci");
//		ref.setSeqNum("0");
//		ref.setSeqNum(reqChkTxn.getPayee().getSeqNum());
//		String settCurr = reqChkTxn.getPayee().getAmount().getCurr();
//		ref.setSettCurrency(settCurr);
//		ref.setType(RefType.PAYEE);
//		listRef.add(ref);
//		respChkTxn.setResp(resp);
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
//	/*
//	 * Validate if all the inputs are set as per the specification
//	 */
//	public RespChkTxn build() throws MessageBuilderException {
//		
//		if(respChkTxn.getTxn()==null  || respChkTxn.getTxn().getType() == null || respChkTxn.getResp()==null || respChkTxn.getHead()==null ) {
//			print(respChkTxn);
//			throw new MessageBuilderException("Unable to create RespChkTxn. Verify all the inputs required.");
//		}else if( "SUCCESS" ==respChkTxn.getResp().getResult() && respChkTxn.getResp().getRef().isEmpty()) {
//			print(respChkTxn);
//			throw new MessageBuilderException("Unable to create RespChkTxn. Ref tags not present Verify all the inputs required.");
//		}
//		return respChkTxn;
//	}
//
//	private void print(RespChkTxn req) {
//		//System.out.println(Log.toJaxbXml(req));
//		
//	}
//
//}




