//package com.olivecrypto.imps.xml.util;
//
//import java.text.DateFormat;
//import java.text.SimpleDateFormat;
//import java.time.OffsetDateTime;
//import java.time.format.DateTimeFormatter;
//import java.util.Date;
//import java.util.GregorianCalendar;
//import java.util.List;
//
//import javax.xml.datatype.DatatypeConfigurationException;
//import javax.xml.datatype.DatatypeFactory;
//import javax.xml.datatype.XMLGregorianCalendar;
//
//
//import org.npci.upi.schema.AccountDetailType;
//import org.npci.upi.schema.AccountType;
//import org.npci.upi.schema.AccountType.Detail;
//import org.npci.upi.schema.Ack;
//import org.npci.upi.schema.AddressType;
//import org.npci.upi.schema.AmountType;
//import org.npci.upi.schema.CredSubType;
//import org.npci.upi.schema.CredType;
//import org.npci.upi.schema.CredsType;
//import org.npci.upi.schema.CredsType.Cred;
//import org.npci.upi.schema.CredsType.Cred.Data;
//import org.npci.upi.schema.DeviceTagNameType;
//import org.npci.upi.schema.DeviceType;
//import org.npci.upi.schema.DeviceType.Tag;
//
//import olivecrypto.imps.util.DateUtil;
//import olivecrypto.imps.util.Util;
//
//import org.npci.upi.schema.ErrorMessage;
//import org.npci.upi.schema.HeadType;
//import org.npci.upi.schema.IdentityConstant;
//import org.npci.upi.schema.IdentityType;
//import org.npci.upi.schema.InfoType;
//import org.npci.upi.schema.InstitutionAttrType;
//import org.npci.upi.schema.InstitutionBeneficiary;
//import org.npci.upi.schema.InstitutionName;
//import org.npci.upi.schema.InstitutionOrginatorType;
//import org.npci.upi.schema.InstitutionOriginator;
//import org.npci.upi.schema.InstitutionOriginatorAddress;
//import org.npci.upi.schema.InstitutionPurpose;
//import org.npci.upi.schema.InstitutionRoute;
//import org.npci.upi.schema.InstitutionType;
//import org.npci.upi.schema.PayConstant;
//import org.npci.upi.schema.PayTrans;
//import org.npci.upi.schema.PayeeType;
//import org.npci.upi.schema.PayeesType;
//import org.npci.upi.schema.PayerConstant;
//import org.npci.upi.schema.PayerType;
//import org.npci.upi.schema.RatingType;
//import org.npci.upi.schema.Ref;
//import org.npci.upi.schema.RefType;
//import org.npci.upi.schema.ReqChkTxn;
//import org.npci.upi.schema.ReqPay;
//import org.npci.upi.schema.ReqValAdd;
//import org.npci.upi.schema.TxnSubType;
//import org.npci.upi.schema.WhiteListedConstant;
//
//public class MessageUtil {
//
//	public static final String HEAD_VER = "2.0";
//	public static final String HEAD_PRODTYPE = "IMPS";
//
//	public static final String TXN_REFURL = "https://www.npci.org.in/";
//	public static final String TXN_REFCATEGORY = "00";
//	public static final String TXN_TYPE = "PAY";
//	public static final String TXN_PURPOSE = "00";
//	public static final String TXN_INITIATIONMODE = "00";
//
//	public static final String PAYER_ADDR = "";
//	public static final String PAYER_SEQNUM = "1";
//	public static final String PAYER_TYPE = "PERSON";
//
//	public static final String INFO_TYPE = "BANK";
//	public static final String INFO_VERIFIEDADDRESS = "TRUE";
//
//	public static final String DEVICE_TYPE = "MOB";
//
//	public static final String AC_ADDRTYPE = "MOBILE";
//
//	public static final String AMOUNT_CURR = "INR";
//
//	public static final String PAYEES_SEQNUM = "1";
//	public static final String PAYEES_CODE = "0000";
//	public static final String PAYEES_TYPE = "PERSON";
//
//	public static AccountType getAccountTypeP2P(String mobile, String mmid) {
//		AccountType ac = new AccountType();
//		ac.setAddrType(AddressType.MOBILE);
//		List<Detail> details = ac.getDetail();
//		Detail d1 = new Detail();
//		d1.setName(AccountDetailType.MOBNUM);
//		d1.setValue(mobile);
//		Detail d2 = new Detail();
//		d2.setName(AccountDetailType.MMID);
//		d2.setValue(mmid);
//		details.add(d1);
//		details.add(d2);
//		return ac;
//	}
//
//	public static String getRemittorAccountType(String de03) {
//
//		String atype = de03.substring(3, 5);
//		if ("10".equals(atype)) {
//			return "SAVINGS";
//		} else if ("11".equals(atype)) {
//			return "CURRENT";
//		}
//		return "DEFAULT";
//	}
//
//	public static String getInitiatingChannel(List<Tag> list) {
//		for (Tag tag : list) {
//			if (tag.getName() == DeviceTagNameType.MOBILE) {
//				return "MOB";
//			}
//		}
//		return null;
//	}
//
//	public static String getPosEntryModeDE22(List<Tag> list) {
//		for (Tag tag : list) {
//			if (tag.getName() == DeviceTagNameType.MOBILE) {
//				return "019";
//			} else {
//				return "012";
//			}
//		}
//		return null;
//	}
//
//	public static String getPosEntryModeDE25() {
//		return "00";
//	}
//
//	public static AccountType getAccountTypeP2A(String acType, String acNumber, String ifsc) {
//
//		AccountType ac = new AccountType();
//		ac.setAddrType(AddressType.ACCOUNT);
//		List<Detail> details = ac.getDetail();
//		Detail d1 = new Detail();
//		d1.setName(AccountDetailType.ACTYPE);
//		d1.setValue(acType.toUpperCase());
//		Detail d2 = new Detail();
//		d2.setName(AccountDetailType.ACNUM);
//		d2.setValue(acNumber);
//		Detail d3 = new Detail();
//		d3.setName(AccountDetailType.IFSC);
//
//		d3.setValue(ifsc);
//		details.add(d1);
//		details.add(d2);
//		details.add(d3);
//		return ac;
//	}
//
//	public static void main(String[] args) {
//		System.out.println("Ts : "+getIsoLocalTime("2022-03-09T17:52:24+05:30"));
//	}
//	public static String getIsoLocalTime(String ts) {
//		DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ssXXXXX");
//		OffsetDateTime odtInstanceAtOffset = OffsetDateTime.parse(ts, DATE_TIME_FORMATTER);
//		String replaceAll = odtInstanceAtOffset.format(DateTimeFormatter.ISO_LOCAL_TIME).replaceAll("\\:", "");
//		String[] split = replaceAll.split("\\.");
//
//		return split[0];
//
//	}
//
//	public static String getIsoLocalDate(String ts) {
//		DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("uuuu-MM-dd'T'HH:mm:ssXXXXX");
//		OffsetDateTime odtInstanceAtOffset = OffsetDateTime.parse(ts, DATE_TIME_FORMATTER);
//		String mmdd = odtInstanceAtOffset.format(DateTimeFormatter.ISO_LOCAL_DATE).replaceAll("\\-", "");
//		return mmdd.substring(4);
//
//	}
//
//	public static XMLGregorianCalendar getXmlDate(Date date) {
//		XMLGregorianCalendar xmldate = null;
//		try {
//			xmldate = DatatypeFactory.newInstance()
//					.newXMLGregorianCalendar(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.S").format(date));
//		} catch (DatatypeConfigurationException e) {
//			e.printStackTrace();
//		}
//		return xmldate;
//	}
//
//	public static XMLGregorianCalendar getDate() {
//		GregorianCalendar c = new GregorianCalendar();
//		c.setTime(new Date());
//		XMLGregorianCalendar date2 = null;
//		try {
//			String FORMATER = "yyyy-MM-dd'T'HH:mm:ssXXX";
//			DateFormat format = new SimpleDateFormat(FORMATER);
//			date2 = DatatypeFactory.newInstance().newXMLGregorianCalendar(format.format(new Date()));
//		} catch (DatatypeConfigurationException e) {
//			e.printStackTrace();
//		}
//		return date2;
//	}
//
//	public static String getDeviceInfo(DeviceType deviceType, DeviceTagNameType deviceTagNameType) {
//
//		List<Tag> tags = deviceType.getTag();
//		for (Tag t : tags) {
//			if (t.getName() == deviceTagNameType) {
//				return t.getValue();
//			}
//		}
//		return null;
//	}
//
//	public static Ref getRefType(List<Ref> refList, RefType refType) {
//
//		for (Ref ref : refList) {
//			if (ref.getType() == refType) {
//				return ref;
//			}
//		}
//		return null;
//	}
//
//	public static String getAccountDetails(List<Detail> details, AccountDetailType accountDetailType) {
//
//		for (Detail detail : details) {
//			if (detail.getName().equals(accountDetailType)) {
//				return detail.getValue();
//			}
//		}
//		return null;
//	}
//
//	public static Ack getAck(String msgId, String api, List<ErrorMessage> list) {
//		Ack ack = new Ack();
//		ack.setReqMsgId(msgId);
//		ack.setTs(DateUtil.getDate().toString());
//		ack.setApi(api);
//
//		if (list != null && !list.isEmpty()) {
//			ack.setErr("01");
//			ack.getErrorMessages().addAll(list);
//		}
//
//		return ack;
//	}
//
//	public static String getCurrency(String curr) {
//
//		if ("INR".equalsIgnoreCase(curr)) {
//			return "356";
//		}
//
//		return null;
//	}
//
//	public static HeadType getHeadType(ISOMsg msg) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(msg.getString(32));
//		head.setMsgId(Util.getBankMessageId(msg.getString(41).substring(0, 3)));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		return head;
//	}
//
//	public static PayerType getPayerType(ISOMsg msg, SimpleTLV tlv, String remitterIfsc) {
//		PayerType payerType = new PayerType();
//		// hardcoded while validation
//		// payerType.setAddr("109211@axb");
//		payerType.setAddr(msg.getString(32) + "@" + msg.getString(41).substring(0, 3).toLowerCase());
//		// changes to 046 to 045
//		payerType.setName(tlv.getStringValue("045"));
//		payerType.setSeqNum(MessageUtil.PAYER_SEQNUM);
////		payerType.setType(PayerConstant.ENTITY);
//		payerType.setType(getEntityType(msg.getString(18)));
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
//		payerType.setCreds(ct);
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
//		String processingCode = msg.getString(3);
//
//		if (processingCode.startsWith("9043")) {
//
//			InstitutionType institution = new InstitutionType();
//
//			institution.setRoute(InstitutionRoute.RDA);
//			institution.setType(InstitutionAttrType.BANK);
//			InstitutionName name = new InstitutionName();
//			name.setAcNum(tlv.getStringValue("071"));
//			name.setIfsc(tlv.getStringValue("070"));
//			name.setValue(tlv.getStringValue("072"));
//
//			institution.setName(name);
//
//			InstitutionPurpose purpose = new InstitutionPurpose();
//			purpose.setCode(tlv.getStringValue("077"));
//			purpose.setNote(tlv.getStringValue("051"));
//
//			institution.setPurpose(purpose);
//
//			InstitutionOriginator originator = new InstitutionOriginator();
//
//			originator.setName(tlv.getStringValue("073"));
//			originator.setRefNo(msg.getString("37"));
//			originator.setType(InstitutionOrginatorType.INDIVIDUAL);
//
//			InstitutionOriginatorAddress address = new InstitutionOriginatorAddress();
//
//			address.setLocation(tlv.getStringValue("075"));
//
//			originator.setAddress(address);
//
//			institution.setOriginator(originator);
//
//			InstitutionBeneficiary beneficiary = new InstitutionBeneficiary();
//			beneficiary.setName(tlv.getStringValue("076"));
//
//			institution.setBeneficiary(beneficiary);
//
//			payerType.setInstitution(institution);
//
//		}
//
//		return payerType;
//	}
//
//	public static PayeesType getPayeesType(ISOMsg msg, SimpleTLV tlv) {
//
//		PayeesType payeesType = new PayeesType();
//
//		// PAYEES
//		PayeeType payeeType = new PayeeType();
//		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
////		payeeType.setCode(MessageUtil.PAYEES_CODE);
//		payeeType.setCode(msg.getString(18));
//		payeeType.setType(getEntityType(msg.getString(18)));
////		payeeType.setType(PayerConstant.PERSON);
//
//		// INFO
//		InfoType info = new InfoType();
//		IdentityType idType = new IdentityType();
//		idType.setId("");
//		idType.setType(IdentityConstant.ACCOUNT);
//		idType.setVerifiedName(tlv.getStringValue("045"));
//		info.setIdentity(idType);
//		// payeeType.setInfo(info);
//
//		// ACC
//
//		if (tlv.getStringValue("001").equals("48") || tlv.getStringValue("001").equals("34")) {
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
//		} else if (tlv.getStringValue("001").equals("45") || tlv.getStringValue("001").equals("32")) {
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
//		// AMOUNT
//		AmountType amountType = new AmountType();
//		amountType.setCurr(MessageUtil.AMOUNT_CURR);
//
//		String last2 = msg.getString(4).substring(msg.getString(4).length() - 2);
//		String firstdigits = msg.getString(4).substring(0, msg.getString(4).length() - 2);
//		amountType.setValue(ISOUtil.zeroUnPad(firstdigits) + "." + last2);
//		payeeType.setAmount(amountType);
//
//		payeesType.getPayee().add(payeeType);
//
//		return payeesType;
//	}
//
//	public static PayTrans getPayTrans(ISOMsg msg, SimpleTLV tlv) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//		payTrans.setNote(tlv.getStringValue("051"));
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.PAY);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		String processingCode = msg.getString(3);
//		if (!processingCode.startsWith("9043")) {
//			payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//		} else {
//			payTrans.setInitiationMode("12");
//		}
//
//		return payTrans;
//	}
//
//	public static PayerType getPayerTypeForChkTxn(ISOMsg msg, SimpleTLV tlv, String remitterIfsc) {
//		PayerType payerType = new PayerType();
//		// hardcoded while validation
//		payerType.setAddr(msg.getString(32) + "@" + msg.getString(41).substring(0, 3).toLowerCase());
//		// changes to 046 to 045
//		payerType.setName(tlv.getStringValue("045"));
//		payerType.setSeqNum(MessageUtil.PAYER_SEQNUM);
////		payerType.setType(PayerConstant.ENTITY);
//		payerType.setType(getEntityType(msg.getString(18)));
//		payerType.setCode(msg.getString(18));
//
//		// INFO
//		InfoType info = new InfoType();
//		IdentityType idType = new IdentityType();
//		String remiIFSC = remitterIfsc;
//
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
//		return payerType;
//	}
//
//	public static PayTrans getPayTransForChkTxn(ISOMsg msg, SimpleTLV tlv, ReqPay reqPay) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//		payTrans.setNote(tlv.getStringValue("051"));
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(reqPay.getTxn().getTs());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CHK_BANK_STATUS);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//		payTrans.setSubType(TxnSubType.PAY);
//		payTrans.setOrgRrn(msg.getString(37));
//		payTrans.setOrgTxnDate(reqPay.getTxn().getTs());
//		payTrans.setOrgTxnId(reqPay.getTxn().getId());
//		return payTrans;
//	}
//
//	public static PayeeType getPayeeType(ISOMsg msg, SimpleTLV tlv) {
//
//		PayeeType payeeType = new PayeeType();
//		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
////		payeeType.setCode(MessageUtil.PAYEES_CODE);
////		payeeType.setType(PayerConstant.PERSON);
//		payeeType.setType(getEntityType(msg.getString(18)));
//		payeeType.setCode(msg.getString(18));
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
//		return payeeType;
//	}
//
//	public static PayTrans getPayTransForReqValAdd(ISOMsg msg, SimpleTLV tlv) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//		payTrans.setNote(tlv.getStringValue("051"));
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setType(PayConstant.NAME_ENQ);
//		payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//		return payTrans;
//	}
//
//	public static PayerType getPayerTypeForReqValAdd(ISOMsg msg, SimpleTLV tlv, String remitterIfsc) {
//		PayerType payerType = new PayerType();
//		// hardcoded while validation
//		payerType.setAddr(msg.getString(32) + "@" + msg.getString(41).substring(0, 3).toLowerCase());
//		// changes to 046 to 045
//		payerType.setName(tlv.getStringValue("045"));
//		payerType.setSeqNum(MessageUtil.PAYER_SEQNUM);
////		payerType.setType(PayerConstant.ENTITY);
////		payerType.setCode(msg.getString(18));
//		payerType.setType(getEntityType(msg.getString(18)));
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
////		String code = msg.getString(42);
////		// need to change for kotak
////		String cardCode = code.substring(0, 3) + "91" + code.substring(3, 13);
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
//		return payerType;
//	}
//
//	public static PayeeType getPayeeTypeForReqValAdd(ISOMsg msg, SimpleTLV tlv) {
//
//		PayeeType payeeType = new PayeeType();
//		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
////		payeeType.setCode(MessageUtil.PAYEES_CODE);
////		payeeType.setType(PayerConstant.PERSON);
//		payeeType.setType(getEntityType(msg.getString(18)));
//		payeeType.setCode(msg.getString(18));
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
//
//			payeeType.setAc(accountType);
//
//		}
//
//		return payeeType;
//	}
//
//	public HeadType getHeadTypeRespPay(ISOMsg msg, String orgid) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(orgid);
//		head.setMsgId(Util.getBankMessageId(msg.getString(41).substring(0, 3)));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		return head;
//	}
//
//	public static HeadType getHeadTypeRespPayWithBankCode(String orgid, String bankCode) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(orgid);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		return head;
//	}
//
//	public static HeadType getHeadTypeRespChkTxn(String orgid, String bankCode) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(orgid);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		return head;
//	}
//
//	public static HeadType getHeadTypeRespValAdd(String orgid, String bankCode) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(orgid);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		head.setProdType(MessageUtil.HEAD_PRODTYPE);
//		return head;
//	}
//
//	public PayTrans getPayTransRespPay(ISOMsg msg, SimpleTLV tlv) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(Util.getBankTxnid(msg.getString(41).substring(0, 3)));
//		payTrans.setNote(tlv.getStringValue("051"));
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CREDIT);
//		payTrans.setSubType(TxnSubType.PAY);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
//		return payTrans;
//	}
//
//	public static PayTrans getPayTransRespPayWithBankCode(ISOMsg msg, SimpleTLV tlv, ReqPay reqPay) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(reqPay.getTxn().getId());
//		payTrans.setNote(tlv.getStringValue("051") != null ? tlv.getStringValue("051") : reqPay.getTxn().getNote());
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CREDIT);
//		payTrans.setSubType(TxnSubType.PAY);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(reqPay.getTxn().getInitiationMode());
//		return payTrans;
//	}
//
//	public static PayTrans getPayTransRespChkTxn(ReqChkTxn reqPay, ISOMsg msg, SimpleTLV tlv) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(reqPay.getTxn().getId());
//		payTrans.setNote(tlv.getStringValue("051") != null ? tlv.getStringValue("051") : reqPay.getTxn().getNote());
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
//		payTrans.setType(PayConstant.CHK_TXN);
//		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
//		payTrans.setInitiationMode(reqPay.getTxn().getInitiationMode());
//		payTrans.setSubType(TxnSubType.CREDIT);
//
//		if (null != reqPay.getTxn().getOrgRrn())
//			payTrans.setOrgRrn(reqPay.getTxn().getOrgRrn());
//
//		payTrans.setOrgTxnDate(reqPay.getTxn().getTs());
//		payTrans.setOrgTxnId(reqPay.getTxn().getId());
//
//		if (null != reqPay.getTxn().getOrgMsgId())
//			payTrans.setOrgMsgId(reqPay.getTxn().getOrgMsgId());
//
//		return payTrans;
//	}
//
//	public static PayTrans getPayTransRespValAdd(ISOMsg msg, SimpleTLV tlv, ReqValAdd reqPay) {
//
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(reqPay.getTxn().getId());
//		payTrans.setNote(tlv.getStringValue("051") != null ? tlv.getStringValue("051") : reqPay.getTxn().getNote());
//		payTrans.setCustRef(msg.getString(37));
//		payTrans.setRefId(msg.getString(11));
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setType(PayConstant.NAME_ENQ);
//		return payTrans;
//	}
//	
//	
//	public static HeadType getRespHead(String orgId, String bankCode) {
//		HeadType head = new HeadType();
//		head.setVer(MessageUtil.HEAD_VER);
//		head.setTs(DateUtil.getDate().toString());
//		head.setOrgId(orgId);
//		head.setMsgId(Util.getBankMessageId(bankCode));
//		return head;
//	}
//	
//	public static PayerConstant getEntityType(String mcc) {
//		if(mcc.equals("4814")) {
//			return PayerConstant.PERSON;
//			//return PayerConstant.ENTITY;
//		}
//		else if(mcc.equals("4513")) {
//			return PayerConstant.ENTITY;
//		}
//		else if(mcc.equals("4512")) {
//			return PayerConstant.ENTITY;
//		}
//		else if(mcc.equals("6010")) {
//			return PayerConstant.ENTITY;
//		}
//		else if(mcc.equals("4829")) {
//			return PayerConstant.PERSON;
//			//return PayerConstant.ENTITY;//Changed for ISO-XML Certification
//		}
//		else if(mcc.equals("6011")) {
//			return PayerConstant.PERSON;
//			//return PayerConstant.ENTITY;
//		}
//		else if(mcc.equals("6012")) {
//			return PayerConstant.ENTITY;
//		}
//		else {
//			return PayerConstant.ENTITY;
//		}
//		
//	}
//	
//	public static Ref getRef(List<Ref> refs, RefType refType) {
//		if(refs==null || refs.isEmpty()) return null;
//		for (Ref ref : refs) {
//			if(ref.getType().equals(refType)) return ref;
//		}
//		return null;
//	}
//}



