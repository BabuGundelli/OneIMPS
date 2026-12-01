package olivecrypto.imps.builders;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.jpos.iso.ISOUtil;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.AmountType;
import olivecrypto.imps.msg.DeviceTagNameType;
import olivecrypto.imps.msg.DeviceType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.IdentityConstant;
import olivecrypto.imps.msg.IdentityType;
import olivecrypto.imps.msg.InfoType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.PayeeType;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.PayerType;
import olivecrypto.imps.msg.RatingType;
import olivecrypto.imps.msg.ReqChkTxn;
import olivecrypto.imps.msg.TxnSubType;
import olivecrypto.imps.msg.WhiteListedConstant;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.Util;

@Slf4j
public class ReqCheckTxnBuilder {


	private ReqChkTxn reqChkTxn = new ReqChkTxn();
	
	public static  ReqCheckTxnBuilder create() {
		return new ReqCheckTxnBuilder();
	}
	
	//preparing head tag
	public ReqCheckTxnBuilder withHead(String orgId, String bankName) {
		try {
			HeadType head = new HeadType();
			head.setVer(MessageUtil.HEAD_VER);
			Date txnDate = new Date();
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
			String formattedDate = formatter.format(txnDate);
			head.setTs(formattedDate);
			head.setOrgId(orgId);
			head.setMsgId(Util.getBankMessageId(bankName));
			head.setProdType(MessageUtil.HEAD_PRODTYPE);
			reqChkTxn.setHead(head);
			return this;
		} catch (Exception e) {
			log.error("Exception :{}", e);
			return null;
		}
	}
	
	//preparing txn tag
	public ReqCheckTxnBuilder withTxn(TranLog tranLog, String txnid,String refUrl) {
		PayTrans payTrans = new PayTrans();
		payTrans.setId(txnid);
		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
		payTrans.setType(PayConstant.CHK_BANK_STATUS);
		payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
		payTrans.setInitiationMode(MessageUtil.TXN_INITIATIONMODE);
		payTrans.setRefUrl(refUrl);
		payTrans.setCustRef(tranLog.getRrn());
		payTrans.setRefId(tranLog.getStan());
		payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
		payTrans.setSubType(TxnSubType.PAY);
		payTrans.setOrgRrn(tranLog.getRrn());
		payTrans.setOrgTxnDate(tranLog.getOriginalTS());
		payTrans.setTs(DateUtil.getDate().toString());
		payTrans.setOrgTxnId(tranLog.getTxnid());
		String note = tranLog.getRemarks();
		payTrans.setNote(note != null && !note.isBlank() ? note.strip() : "IMPS");
		reqChkTxn.setTxn(payTrans);
		return this;
	}
	//preparing payer tag
	public ReqCheckTxnBuilder withPayer(TranLog tranLog, String txnid, String acquirerId, String remitterIfsc, String bankName, String type,IMPSReqTrace trace) {

		//payer
		PayerType payerType = new PayerType();
		payerType.setAddr(acquirerId + "@" + bankName.toLowerCase()); //ACQUIRER_ID@BANK_CODE
		payerType.setName(tranLog.getRemittorname());
		payerType.setSeqNum(MessageUtil.PAYER_SEQNUM);
		payerType.setType(OutwardUtil.getEntityType(tranLog.getMcc()));
		payerType.setCode(tranLog.getMcc());
		//INFO
		InfoType info = new InfoType();
		IdentityType idType = new IdentityType();
		String remiIFSC = remitterIfsc;
		idType.setId(tranLog.getRemittoraccountnumber() + "|" + remiIFSC);
		idType.setType(IdentityConstant.ACCOUNT);
		idType.setVerifiedName(tranLog.getRemittorname());
		info.setIdentity(idType);
		RatingType ratingType = new RatingType();
		ratingType.setVerifiedAddress(WhiteListedConstant.TRUE);
		info.setRating(ratingType);
		payerType.setInfo(info);
		
		// DEVICE
		DeviceType deviceType = new DeviceType();
		DeviceType.Tag dtMobile = new DeviceType.Tag();
		dtMobile.setName(DeviceTagNameType.MOBILE);
		dtMobile.setValue(tranLog.getRemittorMobileNumber());
		deviceType.getTag().add(dtMobile);
		
		DeviceType.Tag dtLocation = new DeviceType.Tag();
		dtLocation.setName(DeviceTagNameType.LOCATION);
		String location = generatingLocation(tranLog, bankName);
		dtLocation.setValue(location);
		deviceType.getTag().add(dtLocation);
		
		DeviceType.Tag dtType = new DeviceType.Tag();
		dtType.setName(DeviceTagNameType.TYPE);
		dtType.setValue(tranLog.getTranChannel()); //ORIGINAL_CHANNEL -056 TRAN_INIT_CHANNEL_NAME
		deviceType.getTag().add(dtType);
		
		DeviceType.Tag dtCardId = new DeviceType.Tag();
		dtCardId.setName(DeviceTagNameType.CARD_ACCP_TR_ID);
		dtCardId.setValue(bankName + tranLog.getRemittorMobileNumber().substring(tranLog.getRemittorMobileNumber().length() - (8 - bankName.length()))); //bankName + REMITTOR_MOBILE_NUMBER.substring(REMITTOR_MOBILE_NUMBER.length() - (8 - bankName.length()))
		deviceType.getTag().add(dtCardId);
		
		DeviceType.Tag dtCardCode = new DeviceType.Tag();
		dtCardCode.setName(DeviceTagNameType.CARD_ACC_ID_CODE);
		dtCardCode.setValue(bankName+tranLog.getRemittorMobileNumber()); // bankName + REMITTOR_MOBILE_NUMBER
		deviceType.getTag().add(dtCardCode);
		payerType.setDevice(deviceType);

		// Amount
		AmountType amountType = new AmountType();
		amountType.setCurr(MessageUtil.AMOUNT_CURR);
		String amount = String.valueOf(tranLog.getAmount());
		String last2 = amount.substring(amount.toString().length() - 2);
		String firstdigits = amount.substring(0, amount.length() - 2);
		amountType.setValue(ISOUtil.zeroUnPad(firstdigits) + "." + last2);
		payerType.setAmount(amountType);
		
		//Acc
		AccountType accountType = new AccountType();
		accountType.setAddrType(AddressType.MOBILE);
		List<Detail> listdetail = accountType.getDetail();
		//Details
		Detail detail = new Detail();
		detail.setName(AccountDetailType.ACTYPE);
		detail.setValue((String) trace.contextMap.getOrDefault("REMITTER_ACCTYPE", ReqTraceFields.SAVINGS));
		listdetail.add(detail);
		
		Detail detail1 = new Detail();
		detail1.setName(AccountDetailType.MMID);
		detail1.setValue(tranLog.getRemittormmid());//RemitterMMID
		listdetail.add(detail1);
		
		Detail detail2 = new Detail();
		detail2.setName(AccountDetailType.MOBNUM);
		detail2.setValue(tranLog.getRemittorMobileNumber().length()==10?"91" + tranLog.getRemittorMobileNumber():tranLog.getRemittorMobileNumber());//Remittermobile
		listdetail.add(detail2);
		
		payerType.setAc(accountType);
		
		reqChkTxn.setPayer(payerType);
		return this;
	}

	public String generatingLocation(TranLog tranLog, String bankName) {
		String bankNamePart = bankName + " "; // Include a space after bankName
		String mobileNumberPart = "MOB" + tranLog.getRemittorMobileNumber().substring(tranLog.getRemittorMobileNumber().length() - 10);
		String suffixPart = "IN";
		int fixedContentLength = bankNamePart.length() + mobileNumberPart.length() + suffixPart.length(); // 18
		int spacesToAdd = 40 - fixedContentLength; // 22 spaces
		String paddingSpaces = " ".repeat(spacesToAdd);
		String result = bankNamePart + paddingSpaces + mobileNumberPart + suffixPart;
		return result;
	}

	//preparing payee tag
	public ReqCheckTxnBuilder withPayee(TranLog tranlog) {
		//payee
		PayeeType payeeType = new PayeeType();
		payeeType.setSeqNum(MessageUtil.PAYEES_SEQNUM);
		payeeType.setCode("0000");
		payeeType.setType(PayerConstant.PERSON);
		//info
		InfoType info = new InfoType();
		IdentityType idType = new IdentityType();
		idType.setId("");
		idType.setType(IdentityConstant.ACCOUNT);
		idType.setVerifiedName(tranlog.getBenename());
		info.setIdentity(idType);
		//AccountType
		if(tranlog.getTrantype().equals("48")) {
			AccountType accountType = new AccountType();
			accountType.setAddrType(AddressType.ACCOUNT);
			List<Detail> listdetail = accountType.getDetail();
			//details
			Detail detail = new Detail();
			detail.setName(AccountDetailType.ACTYPE);
			detail.setValue(ReqTraceFields.SAVINGS);
			listdetail.add(detail);
			
			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.ACNUM);
			detail1.setValue(tranlog.getBeneaccountnumber()); 
			listdetail.add(detail1);
			
			Detail detail2 = new Detail();
			detail2.setName(AccountDetailType.IFSC);
			detail2.setValue(tranlog.getBeneifsc()); 
			listdetail.add(detail2);
			
			payeeType.setAc(accountType);
		}else if(tranlog.getTrantype().equals("45")) {
			AccountType accountType = new AccountType();
			accountType.setAddrType(AddressType.MOBILE);
			List<Detail> listdetail = accountType.getDetail();

			Detail detail = new Detail();
			detail.setName(AccountDetailType.ACTYPE);
			detail.setValue(ReqTraceFields.SAVINGS);
			listdetail.add(detail);

			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.MMID);
			detail1.setValue(tranlog.getBenemmid());
			listdetail.add(detail1);

			Detail detail2 = new Detail();
			detail2.setName(AccountDetailType.MOBNUM);
			detail2.setValue(tranlog.getBeneMobileNumber() != null ? tranlog.getBeneMobileNumber().substring(tranlog.getBeneMobileNumber().length() - 10) : tranlog.getBeneMobileNumber());
			listdetail.add(detail2);

			payeeType.setAc(accountType);

		}
		//Amount
		AmountType payeeamountType = new AmountType();
		payeeamountType.setCurr(MessageUtil.AMOUNT_CURR);
		String payeeamount = String.valueOf(Integer.toString(tranlog.getAmount()));
		String last = payeeamount.substring(payeeamount.toString().length() - 2);
		String amountfirstdigits = payeeamount.substring(0, payeeamount.length() - 2);
		payeeamountType.setValue(ISOUtil.zeroUnPad(amountfirstdigits) + "." + last);
		payeeType.setAmount(payeeamountType);
		reqChkTxn.setPayee(payeeType);
		return this;
	}
	
	public ReqChkTxn build() throws MessageBuilderException {

		if (reqChkTxn.getPayer() == null || reqChkTxn.getHead() == null || reqChkTxn.getTxn() == null) {
			throw new MessageBuilderException("Unable to create ReqChkTxn. Verify all the inputs required.");
		} else if (!"2.0".equals(reqChkTxn.getHead().getVer())
				&& (reqChkTxn.getTxn().getInitiationMode() == null || reqChkTxn.getTxn().getPurpose() == null)) {
			throw new MessageBuilderException(
					"Unable to create ReqCheckTxnBuilder due to upi 2.0 initmode and purpose code are mandatory");
		} else if ((reqChkTxn.getTxn().getType() == PayConstant.PAY || reqChkTxn.getTxn().getType() == PayConstant.DEBIT)
				&& (reqChkTxn.getPayer().getCreds() == null || reqChkTxn.getPayer().getDevice() == null)) {
			throw new MessageBuilderException("Unable to create ReqChkTxn. cred is null.");
		}
		return reqChkTxn;
	}
}
