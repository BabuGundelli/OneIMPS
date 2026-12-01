//package com.olivecrypto.imps.xmlReqBuilder;
//
//import java.util.List;
//
//import com.olivecrypto.imps.npci.Head;
//import com.olivecrypto.imps.npci.Payer;
//import com.olivecrypto.imps.npci.Txn;
//import com.olivecrypto.imps.util.DateUtil;
//
//public class ReqPayBuilder {
//	
//	private ReqPay reqPay=new ReqPay();
//	
//	public  static ReqPayBuilder create() {
//		return new ReqPayBuilder();
//	}
//	
//	
//	public  ReqPayBuilder withHead(Head msg) {
//		HeadType head = new HeadType();
//		head.setVer("2.0");
//		head.setTs(com.olivecrypto.imps.util.DateUtil.getDate().toString());
//		head.setOrgId(msg.getOrgId());
//		head.setMsgId(msg.getMsgId());
//		head.setProdType(msg.getProdType());
//		reqPay.setHead(head);
//		return this;
//	}
//	
//	public ReqPayBuilder withTxn(Txn txn) {
//		PayTrans payTrans = new PayTrans();
//		payTrans.setId(txn.getId());
//		payTrans.setNote(txn.getNote());
//		payTrans.setCustRef(txn.getCustRef());
//		payTrans.setRefId(txn.getRefId());
//		payTrans.setRefUrl("https://www.npci.org.in/");
//		payTrans.setTs(DateUtil.getDate().toString());
//		payTrans.setRefCategory(txn.getRefCategory());
//		payTrans.setType(txn.getType());
//		payTrans.setPurpose(txn.getPurpose());
//		payTrans.setInitiationMode(txn.getInitiationMode());
//		reqPay.setTxn(payTrans);
//	 return this;
//	}
//	
//	
//	public ReqPayBuilder withPayer(Payer payer) {
//
//		PayerType payerType = new PayerType();
//		payerType.setAddr(payer.getAddr());
//		payerType.setName(payer.getName());
//		payerType.setSeqNum(payer.getSeqNum());
//		payerType.setType(payer.getType());
//		payerType.setCode(payer.getCode());
//		InfoType info = new InfoType();
//		IdentityType idType = new IdentityType();
//		idType.setId(payer.getIdentityId());
//		idType.setType(payer.getIdentityType());
//		idType.setVerifiedName(payer.getIdentityVerifiedName());
//		info.setIdentity(idType);
//
//		RatingType ratingType = new RatingType();
//		ratingType.setVerifiedAddress(payer.getRatingVerifiedAddress());
//		info.setRating(ratingType);
//		payerType.setInfo(info);
//
//		Cred cr = new Cred();
//
//		cr.setSubType(CredSubType.NA);
//		cr.setType(CredType.PRE_APPROVED);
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
//		DeviceType deviceType = new DeviceType();
//
//		DeviceType.Tag dtMobile = new DeviceType.Tag();
//		dtMobile.setName(DeviceTagNameType.MOBILE);
//		dtMobile.setValue(payer.device.mobile);
//		deviceType.getTag().add(dtMobile);
//
//		DeviceType.Tag dtLocation = new DeviceType.Tag();
//		dtLocation.setName(DeviceTagNameType.LOCATION);
//		dtLocation.setValue(payer.device.location);
//		deviceType.getTag().add(dtLocation);
//
//		DeviceType.Tag dtType = new DeviceType.Tag();
//		dtType.setName(DeviceTagNameType.TYPE);
//		dtType.setValue(payer.device.type);
//		deviceType.getTag().add(dtType);
//
//		DeviceType.Tag dtCardId = new DeviceType.Tag();
//		dtCardId.setName(DeviceTagNameType.CARD_ACCP_TR_ID);
//		dtCardId.setValue(payer.device.cardAccTrId);
//		deviceType.getTag().add(dtCardId);
//
//		DeviceType.Tag dtCardCode = new DeviceType.Tag();
//		dtCardCode.setName(DeviceTagNameType.CARD_ACC_ID_CODE);
//		dtCardCode.setValue(payer.device.cardAccIdCode);
//		deviceType.getTag().add(dtCardCode);
//
//		payerType.setDevice(deviceType);
//		AmountType amountType = new AmountType();
//		amountType.setCurr(payer.device.mobile);
//
//		amountType.setValue(payer.amountValue);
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
//		detail.setValue(payer.actype);
//		listdetail.add(detail);
//
//		Detail detail1 = new Detail();
//		detail1.setName(AccountDetailType.MMID);
//		detail1.setValue(payer.mmid);
//
//		listdetail.add(detail1);
//
//		Detail detail2 = new Detail();
//
//		detail2.setName(AccountDetailType.MOBNUM);
//		detail2.setValue(payer.mobnum);
//
//		listdetail.add(detail2);
//
//		payerType.setAc(accountType);
//
//			InstitutionType institution = new InstitutionType();
//
//			institution.setRoute(InstitutionRoute.RDA);
//			institution.setType(InstitutionAttrType.BANK);
//			InstitutionName name = new InstitutionName();
//			name.setAcNum(payer.acnum);
//			name.setIfsc(payer.acifsc);
//			name.setValue(payer.);
//
//			institution.setName(name);
//
//			InstitutionPurpose purpose = new InstitutionPurpose();
//			purpose.setCode(payer.);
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
//		reqPay.setPayer(payerType);
//	
//	    return this;
//	}
//
//	
//	
//	
//	public ReqPayBuilder withPayee(ISOMsg msg, SimpleTLV tlv) {
//
//		PayeesType payeesType = new PayeesType();
//		// PAYEES
//		PayeeType payeeType = new PayeeType();
//		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
//		//payeeType.setCode(msg.getString(18));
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
//
//		// ACC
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
//		reqPay.setPayees(payeesType);
//	
// 	   return this;
//	}
//	
//	
//	/*
//	 * Validate if all the inputs are set as per the specification
//	 */
//	public ReqPay build() throws MessageBuilderException {
//		
//		if(reqPay.getPayer()==null || reqPay.getHead()==null || reqPay.getTxn()==null   ) {
//			throw new MessageBuilderException("Unable to create ReqPay. Verify all the inputs required.");
//		}else if(!"2.0".equals(reqPay.getHead().getVer()) && (reqPay.getTxn().getInitiationMode()==null || reqPay.getTxn().getPurpose()==null)) {
//			throw new MessageBuilderException("Unable to create ReqPayBuilder due to upi 2.0 initmode and purpose code are mandatory");
//		}else if( (reqPay.getTxn().getType()==PayConstant.PAY || reqPay.getTxn().getType()==PayConstant.DEBIT) 
//				&& (reqPay.getPayer().getCreds()==null || reqPay.getPayer().getDevice()==null)) {
//			throw new MessageBuilderException("Unable to create ReqPay. cred is null.");
//		}
//		
//		return reqPay;	
//	}
//	
//	
//}




