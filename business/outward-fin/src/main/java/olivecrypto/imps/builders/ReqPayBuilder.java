package olivecrypto.imps.builders;

import java.util.LinkedList;
import java.util.List;

import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.Head;
import olivecrypto.imps.data.Payee;
import olivecrypto.imps.data.Payer;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.domain.ServiceProvider;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.AmountType;
import olivecrypto.imps.msg.CredSubType;
import olivecrypto.imps.msg.CredType;
import olivecrypto.imps.msg.CredsType;
import olivecrypto.imps.msg.CredsType.Cred;
import olivecrypto.imps.msg.CredsType.Cred.Data;
import olivecrypto.imps.msg.DeviceTagNameType;
import olivecrypto.imps.msg.DeviceType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.IdentityConstant;
import olivecrypto.imps.msg.IdentityType;
import olivecrypto.imps.msg.InfoType;
import olivecrypto.imps.msg.InstitutionAttrType;
import olivecrypto.imps.msg.InstitutionBeneficiary;
import olivecrypto.imps.msg.InstitutionName;
import olivecrypto.imps.msg.InstitutionOrginatorType;
import olivecrypto.imps.msg.InstitutionOriginator;
import olivecrypto.imps.msg.InstitutionOriginatorAddress;
import olivecrypto.imps.msg.InstitutionPurpose;
import olivecrypto.imps.msg.InstitutionRoute;
import olivecrypto.imps.msg.InstitutionType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.PayeeType;
import olivecrypto.imps.msg.PayeesType;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.PayerType;
import olivecrypto.imps.msg.RatingType;
import olivecrypto.imps.msg.ReqPay;
import olivecrypto.imps.msg.WhiteListedConstant;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.p2A.P2AOutwardRequest;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.MessageUtil;
import olivecrypto.imps.util.ReqTraceFields;


@Slf4j
public class ReqPayBuilder {

	private ReqPay reqPay = new ReqPay();
	public  ReqPayBuilder create() {
		return new ReqPayBuilder();
	}
	//preparing head tag
	public ReqPayBuilder withHead(Head h) {
		try {
			HeadType head = new HeadType();
			head.setVer(MessageUtil.HEAD_VER);
			head.setTs(DateUtil.getDate().toString());
			head.setOrgId(h.orgId);
			head.setMsgId(h.getMsgId());
			head.setProdType(MessageUtil.HEAD_PRODTYPE);
			reqPay.setHead(head);
			return this;
		} catch (Exception e) {
			log.error("Exception while preparing head type:{}", e);
			return null;
		}
	}
	//preparing txn tag
	public ReqPayBuilder withTxn(Txn txn,IMPSReqTrace trace) {
		try {
			TranLog tranlog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
			PayTrans payTrans = new PayTrans();
			payTrans.setId(txn.id);
			String note = tranlog.getRemarks();
			payTrans.setNote(note != null && !note.isBlank() ? note.strip() : "IMPS");
			payTrans.setCustRef(txn.custRef);
			payTrans.setRefId(txn.refId);
			payTrans.setRefUrl(txn.getRefUrl());
			payTrans.setTs(tranlog.getOriginalTS());
			payTrans.setRefCategory(MessageUtil.TXN_REFCATEGORY);
			payTrans.setType(PayConstant.PAY);
			payTrans.setPurpose(MessageUtil.TXN_PURPOSE);
			payTrans.setInitiationMode("P2AFIRREQPAY".equals(trace.apiName)?"12":MessageUtil.TXN_INITIATIONMODE);
			reqPay.setTxn(payTrans);
			return this;
		}catch(Exception e) {
			log.error("Exception while preparing Txn error :{} ",e);
		}
		return null;
	}

	//preparing payer tag
	public ReqPayBuilder withPayer(Payer payer, String remitterIfsc, IMPSReqTrace trace) {
		try {
			TranLog tranlog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
			ServiceProvider sp = (ServiceProvider) trace.contextMap.get(ReqTraceFields.SERVICEPROVIDER);
			PayerType payerType = new PayerType();
			payerType.setAddr(payer.getAddr());
			payerType.setName(payer.getName());
			payerType.setSeqNum(payer.seqNum);
			payerType.setType(PayerConstant.valueOf(payer.getType()));
			//payerType.setType(MessageUtil.getEntityType(sp.getMcc()));
			payerType.setCode(sp.getMcc());
			// INFO
			InfoType info = new InfoType();
			IdentityType idType = new IdentityType();
			idType.setId(payer.getIdentityId());
			idType.setType(IdentityConstant.BANK);
			idType.setVerifiedName(payer.getIdentityVerifiedName());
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

			// DEVICE
			DeviceType deviceType = new DeviceType();

			DeviceType.Tag dtMobile = new DeviceType.Tag();
			dtMobile.setName(DeviceTagNameType.MOBILE);
			String mobNum = payer.device.mobile.length() == 10 ? "91" + payer.device.mobile : payer.device.mobile;
			dtMobile.setValue(mobNum);
			deviceType.getTag().add(dtMobile);

			DeviceType.Tag dtLocation = new DeviceType.Tag();
			dtLocation.setName(DeviceTagNameType.LOCATION);
			dtLocation.setValue(payer.device.location);
			deviceType.getTag().add(dtLocation);

			DeviceType.Tag dtType = new DeviceType.Tag();
			dtType.setName(DeviceTagNameType.TYPE);
			dtType.setValue(payer.device.type);
			deviceType.getTag().add(dtType);

			DeviceType.Tag dtCardId = new DeviceType.Tag();
			dtCardId.setName(DeviceTagNameType.CARD_ACCP_TR_ID);
			dtCardId.setValue(payer.device.cardAccTrId);
			deviceType.getTag().add(dtCardId);

			DeviceType.Tag dtCardCode = new DeviceType.Tag();
			dtCardCode.setName(DeviceTagNameType.CARD_ACC_ID_CODE);
			dtCardCode.setValue(payer.device.cardAccIdCode);
			deviceType.getTag().add(dtCardCode);

			payerType.setDevice(deviceType);

			// AMOUNT
			AmountType amountType = new AmountType();
			amountType.setCurr(MessageUtil.AMOUNT_CURR);
			String s = String.valueOf(tranlog.getAmount());
			// converting to rupees
			String finalAmount = s.substring(0, s.length() - 2) + "." + s.substring(s.length() - 2);
			amountType.setValue(finalAmount);
			payerType.setAmount(amountType);

			// ACC
			AccountType accountType = new AccountType();
			if (payer.acAddrType.equals(AddressType.ACCOUNT.name())) {
				accountType.setAddrType(AddressType.ACCOUNT);
				List<AccountType.Detail> listdetail = new LinkedList<>();
				AccountType.Detail detail = new AccountType.Detail();
				detail.setName(AccountDetailType.ACTYPE);
				detail.setValue(payer.getActype());
				listdetail.add(detail);
				AccountType.Detail detail1 = new AccountType.Detail();
				detail1.setName(AccountDetailType.ACNUM);
				detail1.setValue(payer.getAcnum());
				listdetail.add(detail1);
				AccountType.Detail detail2 = new AccountType.Detail();
				detail2.setName(AccountDetailType.IFSC);
				detail2.setValue(payer.getAcifsc());
				listdetail.add(detail2);
				accountType.getDetail().addAll(listdetail);
			} else {
				accountType.setAddrType(AddressType.MOBILE);
				List<AccountType.Detail> listdetail = new LinkedList<>();
				AccountType.Detail detail = new AccountType.Detail();
				detail.setName(AccountDetailType.ACTYPE);
				String acType = (payer.getActype() != null) ? payer.getActype() :ReqTraceFields.SAVINGS;
				detail.setValue(acType);
				listdetail.add(detail);
				AccountType.Detail detail1 = new AccountType.Detail();
				detail1.setName(AccountDetailType.MMID);
				detail1.setValue(payer.getMmid());
				listdetail.add(detail1);
				AccountType.Detail detail2 = new AccountType.Detail();
				detail2.setName(AccountDetailType.MOBNUM);
				detail2.setValue(payer.getMobnum());
				listdetail.add(detail2);
				accountType.getDetail().addAll(listdetail);
			}
			payerType.setAc(accountType);
			P2AOutwardRequest req = trace.contextMap.get("P2AREQPAY") != null
					? (P2AOutwardRequest) trace.contextMap.get("P2AREQPAY")
					: (P2AOutwardRequest) trace.contextMap.get("P2AFIRREQPAY");
			String isFir = (req != null && req.reqTrace != null)
					? (String) req.reqTrace.contextMap.get("ISFOREIGNREMITTANCE")
					: null;       
	        if ("Y".equals(isFir)) {
				String rrn = (String) trace.contextMap.get(ReqTraceFields.RRN);
				InstitutionType institution = new InstitutionType();
				institution.setRoute(InstitutionRoute.RDA);
				institution.setType(InstitutionAttrType.BANK);
				
				InstitutionName name = new InstitutionName();
				name.setAcNum(req.fir.respondentAccountNumber);
				name.setIfsc(req.fir.correspondentBankIfsc);
				name.setValue(req.fir.respondentName);
				institution.setName(name);

				InstitutionPurpose purpose = new InstitutionPurpose();
				purpose.setCode(req.fir.purposeCode);
				purpose.setNote(req.remarks);

				institution.setPurpose(purpose);

				InstitutionOriginator originator = new InstitutionOriginator();

				originator.setRefNo(rrn);
				originator.setName(req.fir.originatorName);
				originator.setType(InstitutionOrginatorType.INDIVIDUAL);

				InstitutionOriginatorAddress address = new InstitutionOriginatorAddress();

				address.setLocation(req.fir.originatorAddress);

				originator.setAddress(address);
				institution.setOriginator(originator);
				InstitutionBeneficiary beneficiary = new InstitutionBeneficiary();
				beneficiary.setName(req.fir.beneficiaryCustomerName);
				institution.setBeneficiary(beneficiary);
				payerType.setInstitution(institution);
			
			}
			reqPay.setPayer(payerType);
			return this;
		
		}catch(Exception e) {
			log.error("Exception while preparing Payer error :{} ",e);
		}
		return null;
	}

	//preparing payee tag
	public ReqPayBuilder withPayee(Payee payee,IMPSReqTrace trace) {
		try {
			TranLog tranlog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
			PayeesType payeesType = new PayeesType();
			// PAYEES
			PayeeType payeeType = new PayeeType();
			payeeType.setSeqNum("1");
			payeeType.setCode(payee.getCode());
			payeeType.setType(PayerConstant.PERSON);

			// INFO
			InfoType info = new InfoType();
			IdentityType idType = new IdentityType();
			idType.setId(payee.getIdentityId());
			idType.setType(IdentityConstant.ACCOUNT);
			idType.setVerifiedName(payee.getIdentityVerifiedName());
			info.setIdentity(idType);
			// AMOUNT
			AmountType amountType = new AmountType();
			amountType.setCurr(MessageUtil.AMOUNT_CURR);
			String s = String.valueOf(tranlog.getAmount());
			// converting to rupees
			String finalAmount = s.substring(0, s.length() - 2) + "." + s.substring(s.length() - 2);
			amountType.setValue(finalAmount);
			payeeType.setAmount(amountType);

			// ACC
			AccountType accountType = new AccountType();
			if (payee.acAddrType.equals(AddressType.ACCOUNT.name())) {
				accountType.setAddrType(AddressType.ACCOUNT);
				List<AccountType.Detail> listdetail = new LinkedList<>();
				AccountType.Detail detail = new AccountType.Detail();
				detail.setName(AccountDetailType.ACTYPE);
				detail.setValue(payee.getActype());
				listdetail.add(detail);
				AccountType.Detail detail1 = new AccountType.Detail();
				detail1.setName(AccountDetailType.ACNUM);
				detail1.setValue(payee.getAcnum());
				listdetail.add(detail1);
				AccountType.Detail detail2 = new AccountType.Detail();
				detail2.setName(AccountDetailType.IFSC);
				detail2.setValue(payee.getAcifsc());
				listdetail.add(detail2);
				accountType.getDetail().addAll(listdetail);
			} else {
				//mobile
				accountType.setAddrType(AddressType.MOBILE);
				List<AccountType.Detail> listdetail = new LinkedList<>();
				AccountType.Detail detail = new AccountType.Detail();
				detail.setName(AccountDetailType.ACTYPE);
				detail.setValue(payee.getActype());
				listdetail.add(detail);
				AccountType.Detail detail1 = new AccountType.Detail();
				detail1.setName(AccountDetailType.MMID);
				detail1.setValue(payee.getMmid());
				listdetail.add(detail1);
				AccountType.Detail detail2 = new AccountType.Detail();
				detail2.setName(AccountDetailType.MOBNUM);
				detail2.setValue(payee.getMobileNum());
				listdetail.add(detail2);
				accountType.getDetail().addAll(listdetail);
			}
			payeeType.setAc(accountType);
			payeesType.getPayee().add(payeeType);
			reqPay.setPayees(payeesType);
			return this;
		}catch(Exception e) {
			log.error("Exception while preparing payee error :{} ",e);
		}
		return null;
	}
	/*
	 * Validate if all the inputs are set as per the specification
	 */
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