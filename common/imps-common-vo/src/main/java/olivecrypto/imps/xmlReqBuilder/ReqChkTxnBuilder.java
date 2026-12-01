//package com.olivecrypto.imps.xmlReqBuilder;
//
//import java.util.List;
//
//import org.javatuples.Pair;
//import org.jpos.iso.ISOMsg;
//import org.jpos.iso.ISOUtil;
//import org.npci.upi.schema.AccountDetailType;
//import org.npci.upi.schema.AccountType;
//import org.npci.upi.schema.AccountType.Detail;
//import org.npci.upi.schema.AddressType;
//import org.npci.upi.schema.AmountType;
//import org.npci.upi.schema.CredSubType;
//import org.npci.upi.schema.CredType;
//import org.npci.upi.schema.CredsType;
//import org.npci.upi.schema.CredsType.Cred;
//import org.npci.upi.schema.CredsType.Cred.Data;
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
//import org.npci.upi.schema.ReqChkTxn;
//import org.npci.upi.schema.ReqPay;
//import org.npci.upi.schema.TxnSubType;
//import org.npci.upi.schema.WhiteListedConstant;
//
//import olivecrypto.imps.iso2xml.tags.SimpleTLV;
//import olivecrypto.imps.util.DateUtil;
//import olivecrypto.imps.util.Util;
//import olivecrypto.imps.xml.builder.MessageBuilderException;
//import olivecrypto.imps.xml.util.MessageUtil;
//
//public class ReqChkTxnBuilder {
//
//	private ReqChkTxn reqChkTxn = new ReqChkTxn();
//
//	public static ReqChkTxnBuilder create() {
//		return new ReqChkTxnBuilder();
//	}
//
//	public ReqChkTxnBuilder withHead(ISOMsg msg, String remitterIfsc) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(msg.getString(32));
//		head.setMsgId(Util.getBankMessageId(msg.getString(41).substring(0, 3)));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		reqChkTxn.setHead(head);
//		return this;
//	}
//	
////	public ReqChkTxnBuilder withTxn(ISOMsg msg, SimpleTLV tlv, ReqPay reqPay) {
//	public ReqChkTxnBuilder withTxn(ISOMsg msg, SimpleTLV tlv, Pair<String, String> result) {
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//		payTrans.setNote(tlv.getStringValue("051"));
//		payTrans.setCustRef(msg.getString(37));
////		payTrans.setRefId(msg.getString(37).substring(6));
//		//Added for Sending 8digit Stan in ReqChkTxn
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CHK_BANK_STATUS);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//		payTrans.setSubType(TxnSubType.PAY);
//		payTrans.setOrgRrn(msg.getString(37));
////		payTrans.setOrgTxnDate(reqPay.getTxn().getTs());
////		payTrans.setOrgTxnId(reqPay.getTxn().getId());
//		payTrans.setOrgTxnDate(result.getValue0());
//		payTrans.setOrgTxnId(result.getValue1());
//		reqChkTxn.setTxn(payTrans);
//		return this;
//	}
//	
//	public ReqChkTxnBuilder withTxn(ISOMsg msg, SimpleTLV tlv, ReqChkTxn reqPay) {
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//		payTrans.setNote(tlv.getStringValue("051"));
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CHK_BANK_STATUS);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//		payTrans.setSubType(TxnSubType.PAY);
//		payTrans.setOrgRrn(msg.getString(37));
//		payTrans.setOrgTxnDate(reqPay.getTxn().getOrgTxnDate());
//		payTrans.setOrgTxnId(reqPay.getTxn().getOrgTxnId());
//		reqChkTxn.setTxn(payTrans);
//		return this;
//	}
//	
//	public ReqChkTxnBuilder withPayer(ISOMsg msg, SimpleTLV tlv, String remitterIfsc) {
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
//		if(!Util.isEmpty(tlv.getStringValue("104"))) {
//			remiIFSC=tlv.getStringValue("104");
//		}
//		idType.setId(msg.getString("102") + "|" + remiIFSC);
//		idType.setType(IdentityConstant.ACCOUNT);
//		idType.setVerifiedName(tlv.getStringValue("045"));
//		info.setIdentity(idType);
//
//		RatingType ratingType = new RatingType();
//		ratingType.setVerifiedAddress(WhiteListedConstant.TRUE);
//		info.setRating(ratingType);
//		payerType.setInfo(info);
//
//		Cred cr = new Cred();
//
//		cr.setSubType(CredSubType.NA);
//		cr.setType(CredType.PRE_APPROVED);
//		// cr.setData(value);
//
//		Data dd = new Data();
//
//		dd.setValue("MDB8QVBQUk9WRUQ");
//		cr.setData(dd);
//
//		CredsType ct = new CredsType();
//		ct.getCred().add(cr);
//
//		// payerType.setCreds(ct);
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
//		dtCardCode.setValue(msg.getString(42));
//		deviceType.getTag().add(dtCardCode);
//
//		payerType.setDevice(deviceType);
//
//		// AMOUNT
//		AmountType amountType = new AmountType();
//		amountType.setCurr(MessageUtil.AMOUNT_CURR);
//
//		String last2 = msg.getString(4).substring(msg.getString(4).length() - 2);
//		String firstdigits = msg.getString(4).substring(0, msg.getString(4).length() - 2);
//		amountType.setValue(ISOUtil.zeroUnPad(firstdigits) + "." + last2);
//
//		payerType.setAmount(amountType);
//
//		// ACC
//		AccountType accountType = new AccountType();
//		accountType.setAddrType(AddressType.MOBILE);
//		List<Detail> listdetail = accountType.getDetail();
//
//		Detail detail = new Detail();
//		detail.setName(AccountDetailType.ACTYPE);
//		//Code Added By Mounika as per jira - 4576 
//		if(msg.hasField(128))
//	    detail.setValue(msg.getString(128));
//		else
//		detail.setValue("SAVINGS");
//	    //Code Ended for Jira - 4576
//	    listdetail.add(detail);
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
//		reqChkTxn.setPayer(payerType);
//	
//	    return this;
//	}
//
//	
//	public ReqChkTxnBuilder withPayee(ISOMsg msg, SimpleTLV tlv) {
//
//
//		PayeeType payeeType = new PayeeType();
//		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
//	//	payeeType.setCode(msg.getString(18));
//		payeeType.setCode("0000");
//		//payeeType.setType(MessageUtil.getEntityType(msg.getString(18)));
//		payeeType.setType(PayerConstant.PERSON);
//
//		// INFO
//		InfoType info = new InfoType();
//		IdentityType idType = new IdentityType();
//		idType.setId("");
//		idType.setType(IdentityConstant.ACCOUNT);
//		idType.setVerifiedName(tlv.getStringValue("045"));
//		info.setIdentity(idType);
//
//		// ACC
//
////		if (tlv.getStringValue("001").equals("48") || tlv.getStringValue("001").equals("34")
////				|| tlv.getStringValue("001").equals("30")) {
//		if (tlv.getStringValue("001").equals("48") || tlv.getStringValue("001").equals("36")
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
//		} else if (tlv.getStringValue("001").equals("45") || tlv.getStringValue("001").equals("35")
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
//
//			payeeType.setAc(accountType);
//
//		}
//
//		AmountType amountType = new AmountType();
//		amountType.setCurr(MessageUtil.AMOUNT_CURR);
//
//		String last2 = msg.getString(4).substring(msg.getString(4).length() - 2);
//		String firstdigits = msg.getString(4).substring(0, msg.getString(4).length() - 2);
//		amountType.setValue(ISOUtil.zeroUnPad(firstdigits) + "." + last2);
//		payeeType.setAmount(amountType);
//
//		reqChkTxn.setPayee(payeeType);
//	
// 	   return this;
//	}
//	
//	/*
//	 * Validate if all the inputs are set as per the specification
//	 */
//	public ReqChkTxn build() throws MessageBuilderException {
//		if(reqChkTxn.getTxn()==null || reqChkTxn.getHead()==null  || reqChkTxn.getTxn().getType() == null || reqChkTxn.getTxn().getOrgTxnId()==null) {
//			throw new MessageBuilderException("Unable to create ReqChkTxn. Verify all the inputs required.");
//		}
//		return reqChkTxn;
//	}
//
//}




