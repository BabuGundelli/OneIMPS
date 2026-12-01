//package com.olivecrypto.imps.xmlReqBuilder;
//
//import java.util.List;
//
//import org.jpos.iso.ISOMsg;
//import org.npci.upi.schema.AccountDetailType;
//import org.npci.upi.schema.AccountType;
//import org.npci.upi.schema.AccountType.Detail;
//import org.npci.upi.schema.AddressType;
//import org.npci.upi.schema.DeviceTagNameType;
//import org.npci.upi.schema.DeviceType;
//import org.npci.upi.schema.HeadType;
//import org.npci.upi.schema.IdentityConstant;
//import org.npci.upi.schema.IdentityType;
//import org.npci.upi.schema.InfoType;
//import org.npci.upi.schema.PayConstant;
//import org.npci.upi.schema.PayTrans;
//import org.npci.upi.schema.PayeeType;
//import org.npci.upi.schema.PayerConstant;
//import org.npci.upi.schema.PayerType;
//import org.npci.upi.schema.RatingType;
//import org.npci.upi.schema.ReqValAdd;
//import org.npci.upi.schema.WhiteListedConstant;
//import org.springframework.beans.factory.annotation.Value;
//
//import olivecrypto.imps.iso2xml.tags.SimpleTLV;
//import olivecrypto.imps.util.DateUtil;
//import olivecrypto.imps.util.Util;
//import olivecrypto.imps.xml.builder.MessageBuilderException;
//import olivecrypto.imps.xml.util.MessageUtil;
//
//
//
///**
// * 
// * This class is to prepare request object and return back the same to caller
// *
// */
//public class ReqValAddMsgBuilder {
//	
//	private ReqValAdd reqValAdd = new ReqValAdd();
//
//	public static ReqValAddMsgBuilder create() {
//		return new ReqValAddMsgBuilder();
//	}
//
//	public ReqValAddMsgBuilder withHead(ISOMsg msg, String remitterIfsc) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(msg.getString(32));
//		head.setMsgId(Util.getBankMessageId(msg.getString(41).substring(0, 3)));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		reqValAdd.setHead(head);
//		return this;
//	}
//
//	public ReqValAddMsgBuilder withTxn(ISOMsg msg, SimpleTLV tlv, String note) {
//	PayTrans payTrans = new PayTrans();
//	payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//	payTrans.setNote(tlv.getStringValue("051"));
//	if (tlv.getStringValue("051")==null || tlv.getStringValue("051").isEmpty())		
//		payTrans.setNote(note);
//	
//	
//	payTrans.setCustRef(msg.getString(37));
//	payTrans.setRefId(msg.getString(11));
//	payTrans.setRefUrl("https://www.npci.org.in/");
//	payTrans.setTs(DateUtil.getDate().toString());
//	payTrans.setType(PayConstant.NAME_ENQ);
//	payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//	
//	reqValAdd.setTxn(payTrans);
//	return this;
//	}
//
//	public ReqValAddMsgBuilder withPayer(ISOMsg msg, SimpleTLV tlv, String remitterIfsc) {
//
//		PayerType payerType = new PayerType();
//		// hardcoded while validation
//		payerType.setAddr(msg.getString(32) + "@" + msg.getString(41).substring(0, 3).toLowerCase());
//		// changes to 046 to 045
//		payerType.setName(tlv.getStringValue("045"));
//		payerType.setSeqNum(MessageUtil.PAYER_SEQNUM);
//		payerType.setType(MessageUtil.getEntityType(msg.getString(18)));
//		payerType.setCode(msg.getString(18));
//
//		// INFO
//		InfoType info = new InfoType();
//		IdentityType idType = new IdentityType();
//		String remiIFSC = remitterIfsc;
//
//		idType.setId(msg.getString("102") + "|" + remiIFSC);
//		idType.setType(IdentityConstant.BANK);
//		idType.setVerifiedName(tlv.getStringValue("045"));
//		info.setIdentity(idType);
//
//		RatingType ratingType = new RatingType();
//		ratingType.setVerifiedAddress(WhiteListedConstant.TRUE);
//		info.setRating(ratingType);
//		payerType.setInfo(info);
//
//		// DEVICE
//		DeviceType deviceType = new DeviceType();
//
//		DeviceType.Tag dtMobile = new DeviceType.Tag();
//		dtMobile.setName(DeviceTagNameType.MOBILE);
//		dtMobile.setValue("91" + tlv.getStringValue("050").substring(7));
//		deviceType.getTag().add(dtMobile);
//
//		DeviceType.Tag dtLocation = new DeviceType.Tag();
//		dtLocation.setName(DeviceTagNameType.LOCATION);
//		dtLocation.setValue(msg.getString(43));
//		deviceType.getTag().add(dtLocation);
//
//		DeviceType.Tag dtType = new DeviceType.Tag();
//		dtType.setName(DeviceTagNameType.TYPE);
//		dtType.setValue(tlv.getStringValue("056"));
//		deviceType.getTag().add(dtType);
//
//		DeviceType.Tag dtCardId = new DeviceType.Tag();
//		dtCardId.setName(DeviceTagNameType.CARD_ACCP_TR_ID);
//		dtCardId.setValue(msg.getString(41));
//		deviceType.getTag().add(dtCardId);
//
//		DeviceType.Tag dtCardCode = new DeviceType.Tag();
//		dtCardCode.setName(DeviceTagNameType.CARD_ACC_ID_CODE);
//		// need to change for kotak
//
//		dtCardCode.setValue(msg.getString(42));
//		deviceType.getTag().add(dtCardCode);
//
//		payerType.setDevice(deviceType);
//
//		// ACC
//		AccountType accountType = new AccountType();
//		accountType.setAddrType(AddressType.MOBILE);
//		List<Detail> listdetail = accountType.getDetail();
//
//		Detail detail = new Detail();
//		detail.setName(AccountDetailType.ACTYPE);
//		detail.setValue("SAVINGS");
//
//		listdetail.add(detail);
//
//		Detail detail1 = new Detail();
//		detail1.setName(AccountDetailType.MMID);
//		detail1.setValue(tlv.getStringValue("050").substring(0, 7));
//
//		listdetail.add(detail1);
//
//		Detail detail2 = new Detail();
//
//		detail2.setName(AccountDetailType.MOBNUM);
//		detail2.setValue("91" + tlv.getStringValue("050").substring(7));
//
//		listdetail.add(detail2);
//
//		payerType.setAc(accountType);
//
//		reqValAdd.setPayer(payerType);
//	
//		return this;
//	}
//
//	public ReqValAddMsgBuilder withPayee(ISOMsg msg, SimpleTLV tlv) {
//		PayeeType payeeType = new PayeeType();
//		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
//		/*
//		 * Need to check how to get MCC Code for name enq cases (for PNB Change "0000")...
//		 * */
//		payeeType.setCode("0000");
//	//	payeeType.setType(MessageUtil.getEntityType(msg.getString(18)));
//		payeeType.setType(PayerConstant.PERSON);
//
//		// INFO
//		InfoType info = new InfoType();
//		IdentityType idType = new IdentityType();
//		idType.setId("");
//		idType.setType(IdentityConstant.ACCOUNT);
//		idType.setVerifiedName(tlv.getStringValue("045"));
//		info.setIdentity(idType);
//		// ACC
////		if (tlv.getStringValue("001").equals("48") || tlv.getStringValue("001").equals("31")
////				|| tlv.getStringValue("001").equals("30")) {
//		if (tlv.getStringValue("001").equals("48") || tlv.getStringValue("001").equals("34")
//				|| tlv.getStringValue("001").equals("30")) {
//
//			AccountType accountType = new AccountType();
//			accountType.setAddrType(AddressType.ACCOUNT);
//			List<Detail> listdetail = accountType.getDetail();
//
//			Detail detail = new Detail();
//			detail.setName(AccountDetailType.ACTYPE);
//			detail.setValue("SAVINGS");
//
//			listdetail.add(detail);
//
//			Detail detail1 = new Detail();
//			detail1.setName(AccountDetailType.ACNUM);
//			detail1.setValue(tlv.getStringValue("062"));
//
//			listdetail.add(detail1);
//
//			Detail detail2 = new Detail();
//
//			detail2.setName(AccountDetailType.IFSC);
//			detail2.setValue(tlv.getStringValue("059"));
//
//			listdetail.add(detail2);
//
//			payeeType.setAc(accountType);
//
//		} else if (tlv.getStringValue("001").equals("45") || tlv.getStringValue("001").equals("32")
//				|| tlv.getStringValue("001").equals("31")) {
//
//			AccountType accountType = new AccountType();
//			accountType.setAddrType(AddressType.MOBILE);
//			List<Detail> listdetail = accountType.getDetail();
//
//			Detail detail = new Detail();
//			detail.setName(AccountDetailType.ACTYPE);
//			detail.setValue("SAVINGS");
//
//			listdetail.add(detail);
//
//			Detail detail1 = new Detail();
//			detail1.setName(AccountDetailType.MMID);
//			detail1.setValue(msg.getString(2).substring(0, 4) + tlv.getStringValue("049"));
//
//			listdetail.add(detail1);
//
//			Detail detail2 = new Detail();
//
//			detail2.setName(AccountDetailType.MOBNUM);
//			detail2.setValue(msg.getString(2).substring(msg.getString(2).length() - 10));
//
//			listdetail.add(detail2);
//			payeeType.setAc(accountType);
//		}
//		reqValAdd.setPayee(payeeType);
//	
//		return this;
//	}
//
//	public ReqValAdd build() throws MessageBuilderException {
//
//		if (reqValAdd.getTxn() == null || reqValAdd.getHead() == null || reqValAdd.getPayee() == null) {
//			throw new MessageBuilderException("Unable to create ReqValAdd. Verify all the inputs required.");
//		} else if (reqValAdd.getHead().getVer().equals("2.0")) {
//
//			if (reqValAdd.getPayer().getDevice() == null) {
//				throw new MessageBuilderException("Device details are needed in v2.0");
//			}
//			if (reqValAdd.getPayer().getInfo() == null) {
//				throw new MessageBuilderException("Info details are needed in v2.0");
//			}
//		}
//
//		return reqValAdd;
//	}
//}




