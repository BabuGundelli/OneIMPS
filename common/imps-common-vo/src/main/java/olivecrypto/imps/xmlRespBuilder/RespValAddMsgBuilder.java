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
//import org.npci.upi.schema.ReqValAdd;
//import org.npci.upi.schema.RespTypeValAddr;
//import org.npci.upi.schema.RespValAdd;
//
//import olivecrypto.imps.iso2xml.tags.SimpleTLV;
//import olivecrypto.imps.util.DateUtil;
//import olivecrypto.imps.util.Util;
//import olivecrypto.imps.xml.builder.MessageBuilderException;
//import olivecrypto.imps.xml.util.MessageUtil;
//
//public class RespValAddMsgBuilder {
//	
////	@Value("${orgId:109211}")
////	private String orgId;
//	
//	private RespValAdd respValAdd = new RespValAdd();
//
//	public static RespValAddMsgBuilder create() {
//		return new RespValAddMsgBuilder();
//	}
//
//	public RespValAddMsgBuilder withHead(ISOMsg isoMsg, String bankCode, String orgId) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		//head.setOrgId(isoMsg.getString(32));
//	//	head.setOrgId("109211");
//		head.setOrgId(orgId);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		respValAdd.setHead(head);
//		return this;
//	}
//	public RespValAddMsgBuilder withTxn(ReqValAdd reqValAdd, ISOMsg msg, SimpleTLV tlv) {
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(reqValAdd.getTxn().getId());
//		payTrans.setNote(tlv.getStringValue("051") != null ? tlv.getStringValue("051") : reqValAdd.getTxn().getNote());
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl(MessageUtil.TXN_REFURL);
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setType(PayConstant.NAME_ENQ);
//		payTrans.setInitiationMode(reqValAdd.getTxn().getInitiationMode()!=null ? reqValAdd.getTxn().getInitiationMode(): MessageUtil.TXN_INITIATIONMODE);
//		if(reqValAdd.getTxn().getPurpose()!=null)
//		payTrans.setPurpose(reqValAdd.getTxn().getPurpose());
//		if(reqValAdd.getTxn().getRefCategory()!=null)
//		payTrans.setRefCategory(reqValAdd.getTxn().getRefCategory());
//		respValAdd.setTxn(payTrans);
//		return this;
//	}
//
//	public RespValAddMsgBuilder withResp(ReqValAdd reqValAdd, ISOMsg msg,String regName, String beneacno) {
//		RespTypeValAddr resp = new RespTypeValAddr();
//		resp.setReqMsgId(reqValAdd.getHead().getMsgId());
//		String approvalNum = Util.generateRandomString(6);
//		if ("00".equals(msg.getString("39"))) {
//			resp.setResult("SUCCESS");
//			if(beneacno.length()==10&&(beneacno.startsWith("0")||beneacno.startsWith("5")))//for citi bank
//			{
//				if (msg.hasField(130))
//					resp.setApprovalNum(msg.getString(130));
//				else
//					resp.setApprovalNum(approvalNum);
//			}else {
//			resp.setApprovalNum(approvalNum);
//			}
//			resp.setMaskName(regName);
//			resp.setCode(reqValAdd.getPayee().getCode());
//		} else {
//			resp.setResult("FAILURE");
//			resp.setErrCode(msg.getString("39"));
//			resp.setCode(reqValAdd.getPayee().getCode());
//		}
//		AddressType ac = reqValAdd.getPayee().getAc().getAddrType();
//		List<Detail> detail = reqValAdd.getPayee().getAc().getDetail();
//		if (ac.equals(AddressType.MOBILE)) {
//			resp.setAcNum(beneacno);
//			String ifsc = getAccountDetails(detail, AccountDetailType.MOBNUM);
//			resp.setIFSC(ifsc);
//		//	resp.setAddr(resp.getIFSC() + "@" + resp.getMMID() + ".mmid.npci");
//			
//		} else {
//			String acno = getAccountDetails(detail, AccountDetailType.ACNUM);
//			resp.setAcNum(acno);
//			String ifsc = getAccountDetails(detail, AccountDetailType.IFSC);
//			resp.setIFSC(ifsc);
//		//	resp.setAddr(resp.getAcNum() + "@" + resp.getIFSC() + ".ifsc.npci");
//		}
//		//Code Changed By Mounika as per Jira - 4576
//		if(msg.hasField(128))
//		resp.setAccType(ListedAccountType.valueOf(msg.getString(128)));
//		else
//		resp.setAccType(ListedAccountType.SAVINGS);
//		//Code Ended for Jira - 4576
//		resp.setType("PERSON");
//		respValAdd.setResp(resp);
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
//	public RespValAdd build() throws MessageBuilderException {
//		if(respValAdd.getHead() == null || respValAdd.getResp() == null || respValAdd.getTxn() == null) {
//			print(respValAdd);
//			throw new MessageBuilderException("Unable to create Name Enquiry. Invalid Request prepared ");
//		}
//		return respValAdd;
//	}
//
//	private void print(RespValAdd respValAdd2) {
//		//System.out.println(Log.toJaxbXml(respValAdd2));
//	}
//}




