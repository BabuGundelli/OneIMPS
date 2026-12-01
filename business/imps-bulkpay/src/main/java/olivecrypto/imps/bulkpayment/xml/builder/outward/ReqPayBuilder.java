package olivecrypto.imps.bulkpayment.xml.builder.outward;

import java.util.List;
import java.util.stream.Collectors;

import org.npci.upi.schema.AccountDetailType;
import org.npci.upi.schema.AccountType;
import org.npci.upi.schema.AccountType.Detail;
import org.npci.upi.schema.AddressType;
import org.npci.upi.schema.AmountType;
import org.npci.upi.schema.CredSubType;
import org.npci.upi.schema.CredType;
import org.npci.upi.schema.CredsType;
import org.npci.upi.schema.CredsType.Cred;
import org.npci.upi.schema.CredsType.Cred.Data;
import org.npci.upi.schema.DeviceTagNameType;
import org.npci.upi.schema.DeviceType;
import org.npci.upi.schema.HeadType;
import org.npci.upi.schema.IdentityConstant;
import org.npci.upi.schema.IdentityType;
import org.npci.upi.schema.InfoType;
import org.npci.upi.schema.InstitutionAttrType;
import org.npci.upi.schema.InstitutionBeneficiary;
import org.npci.upi.schema.InstitutionName;
import org.npci.upi.schema.InstitutionOrginatorType;
import org.npci.upi.schema.InstitutionOriginator;
import org.npci.upi.schema.InstitutionOriginatorAddress;
import org.npci.upi.schema.InstitutionPurpose;
import org.npci.upi.schema.InstitutionRoute;
import org.npci.upi.schema.InstitutionType;
import org.npci.upi.schema.PayConstant;
import org.npci.upi.schema.PayTrans;
import org.npci.upi.schema.PayeeType;
import org.npci.upi.schema.PayeesType;
import org.npci.upi.schema.PayerConstant;
import org.npci.upi.schema.PayerType;
import org.npci.upi.schema.RatingType;
import org.npci.upi.schema.ReqPay;
import org.npci.upi.schema.WhiteListedConstant;

import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.exception.MessageBuilderException;
import olivecrypto.imps.bulkpayment.util.DateUtil;
import olivecrypto.imps.bulkpayment.util.MessageConstants;
import olivecrypto.imps.bulkpayment.util.MessageUtil;
import olivecrypto.imps.bulkpayment.util.StringUtils;

public class ReqPayBuilder {

	private ReqPay reqPay = new ReqPay();

	public static ReqPayBuilder create() {
		return new ReqPayBuilder();
	}

	public ReqPayBuilder withHead(PayReqData request) {
		HeadType head = new HeadType();
		head.setVer(MessageConstants.HEAD_VER);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(request.getAcqId());// verify
		head.setMsgId(request.getMsgId());
		head.setProdType(MessageConstants.HEAD_PRODTYPE);
		reqPay.setHead(head);
		return this;
	}

	public ReqPayBuilder withTxn(PayReqData request) {
		PayTrans payTrans = new PayTrans();
		payTrans.setId(request.getTxnid());
		payTrans.setNote(request.getRemarks());
		payTrans.setCustRef(request.getRrn());
		payTrans.setRefId(request.getStan());
		payTrans.setRefUrl("https://www.npci.org.in/");
		if (null != request.getOrgTs()) {
			payTrans.setTs(request.getOrgTs());
		} else {
			payTrans.setTs(DateUtil.getDate().toString());
		}
		payTrans.setRefCategory(MessageConstants.TXN_REFCATEGORY);

		payTrans.setType(PayConstant.PAY);
		// payTrans.setSubType(TxnSubType.PAY);
		payTrans.setPurpose(MessageConstants.BULK_TXN_PURPOSE);
		payTrans.setCategory("00");
		payTrans.setInitiationMode(request.getInstitution());

		reqPay.setTxn(payTrans);
		return this;
	}

	public ReqPayBuilder withPayer(PayReqData request) {
		try {
			PayerType payerType = new PayerType();
			payerType.setAddr(request.getAcqId() + "@" + StringUtils.firstN(3, request.getTid()).toLowerCase());
			payerType.setName(request.getRemittorName());
			payerType.setSeqNum(MessageConstants.PAYER_SEQNUM);
			System.out.println("MCC CODE :: " + request.getMcc());
			payerType.setType(MessageUtil.getEntityType(request.getMcc()));
//		payerType.setType(PayerConstant.ENTITY);//For Production Use Only
			payerType.setCode(request.getMcc());

			InfoType info = new InfoType();
			IdentityType idType = new IdentityType();

			idType.setId(request.getRemiAc() + "|" + request.getRemiIfsc());

			idType.setType(IdentityConstant.BANK);
			idType.setVerifiedName(request.getRemittorName());
			info.setIdentity(idType);

			RatingType ratingType = new RatingType();
			ratingType.setVerifiedAddress(WhiteListedConstant.TRUE);
			info.setRating(ratingType);
			payerType.setInfo(info);

			Cred cr = new Cred();
			cr.setSubType(CredSubType.NA);
			cr.setType(CredType.PRE_APPROVED);

			Data dd = new Data();

			dd.setValue("MDB8QVBQUk9WRUQ");
			cr.setData(dd);

			CredsType ct = new CredsType();
			ct.getCred().add(cr);

			payerType.setCreds(ct);

			DeviceType deviceType = new DeviceType();

			DeviceType.Tag dtMobile = new DeviceType.Tag();
			dtMobile.setName(DeviceTagNameType.MOBILE);
			/*
			 * dtMobile.setValue("91" + request.getRemiMobileNumber());
			 * 
			 * for remitter mobile number we don't need to add "91".
			 */
			dtMobile.setValue(request.getRemiMobileNumber());
			deviceType.getTag().add(dtMobile);

			DeviceType.Tag dtLocation = new DeviceType.Tag();
			dtLocation.setName(DeviceTagNameType.LOCATION);
			dtLocation.setValue(request.getLocation());
			deviceType.getTag().add(dtLocation);

			DeviceType.Tag dtType = new DeviceType.Tag();
			dtType.setName(DeviceTagNameType.TYPE);
			if (request.getDeviceType() == null) {
				dtType.setValue("MOB");
			} else {
				dtType.setValue(request.getDeviceType());
			}
			deviceType.getTag().add(dtType);

			DeviceType.Tag dtCardId = new DeviceType.Tag();
			dtCardId.setName(DeviceTagNameType.CARD_ACCP_TR_ID);
			dtCardId.setValue(request.getTid());
			deviceType.getTag().add(dtCardId);

			DeviceType.Tag dtCardCode = new DeviceType.Tag();
			dtCardCode.setName(DeviceTagNameType.CARD_ACC_ID_CODE);
			dtCardCode.setValue(request.getMid());
			deviceType.getTag().add(dtCardCode);

			payerType.setDevice(deviceType);

			AmountType amountType = new AmountType();
			amountType.setCurr(MessageConstants.AMOUNT_CURR);

			amountType.setValue(request.getAmountInRs());

			payerType.setAmount(amountType);

			AccountType accountType = new AccountType();
			accountType.setAddrType(AddressType.MOBILE);
			List<Detail> listdetail = accountType.getDetail();

			Detail detail = new Detail();
			detail.setName(AccountDetailType.ACTYPE);
			detail.setValue(request.getRemiAcType());

			listdetail.add(detail);

			Detail detail1 = new Detail();
			detail1.setName(AccountDetailType.MMID);
			detail1.setValue(request.getRemiMMID());

			listdetail.add(detail1);

			Detail detail2 = new Detail();

			detail2.setName(AccountDetailType.MOBNUM);
			detail2.setValue(request.getRemiMobileNumber());

			listdetail.add(detail2);

			payerType.setAc(accountType);

			reqPay.setPayer(payerType);
			System.out.println("Before complete payer ::");
			return this;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("IN Exception :::::");
		}
		return this;
	}

	public ReqPayBuilder withPayee(PayReqData request) {
		try {
			System.out.println("starting Payee ::");
			PayeesType payeesType = new PayeesType();
			// PayeeType payeeType = new PayeeType();

			List<PayeeType> payeeTypeList = request.getBeneficiaryDetails().stream().map(req -> {
				PayeeType payeeType = new PayeeType();

				payeeType.setSeqNum(req.getSequenceId().toString());
				payeeType.setCode("0000");
				payeeType.setType(PayerConstant.PERSON);
				payeeType.setPayeeRef(req.getRrn());
				payeeType.setPayeeNote("CustomerPayment");
				payeeType.setPayeeTxnId(req.getTxnid())	;

				if (request.getTranType().equals("48")) {

					AccountType accountType = new AccountType();
					accountType.setAddrType(AddressType.ACCOUNT);
					List<Detail> listdetail = accountType.getDetail();

					Detail detail = new Detail();
					detail.setName(AccountDetailType.ACTYPE);
					detail.setValue(req.getBeneficiaryAccType());

					listdetail.add(detail);

					Detail detail1 = new Detail();
					detail1.setName(AccountDetailType.ACNUM);
					detail1.setValue(req.getBeneficiaryAccNo());

					listdetail.add(detail1);

					Detail detail2 = new Detail();

					detail2.setName(AccountDetailType.IFSC);
					detail2.setValue(req.getBeneficiaryIfsc());

					listdetail.add(detail2);

					payeeType.setAc(accountType);

					AmountType amountType = new AmountType();
					amountType.setCurr(MessageConstants.AMOUNT_CURR);

					amountType.setValue(req.getAmount().toString());
					payeeType.setAmount(amountType);

				}

				return payeeType;
			}).collect(Collectors.toList());

			payeeTypeList.forEach(payeeList -> payeesType.getPayee().add(payeeList));

			reqPay.setPayees(payeesType);
			System.out.println("BEFORE COMPLETING Payee ::");
			return this;
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Exceptionnn ::::");
		}
		return this;
	}

	public ReqPay build() throws MessageBuilderException {

		if (reqPay.getPayer() == null || reqPay.getHead() == null || reqPay.getTxn() == null) {
			throw new MessageBuilderException("Unable to create ReqPay. Verify all the inputs required.");
		} else if (!"2.0".equals(reqPay.getHead().getVer())
				&& (reqPay.getTxn().getInitiationMode() == null || reqPay.getTxn().getPurpose() == null)) {
			throw new MessageBuilderException(
					"Unable to create ReqPayBuilder due to upi 2.0 initmode and purpose code are mandatory");
		} else if ((reqPay.getTxn().getType() == PayConstant.PAY || reqPay.getTxn().getType() == PayConstant.DEBIT)
				&& (reqPay.getPayer().getCreds() == null || reqPay.getPayer().getDevice() == null)) {
			throw new MessageBuilderException("Unable to create ReqPay. cred is null.");
		}

		return reqPay;
	}

}
