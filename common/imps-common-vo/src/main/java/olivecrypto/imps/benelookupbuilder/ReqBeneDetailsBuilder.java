package olivecrypto.imps.benelookupbuilder;

import java.util.List;

import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.BeneficiaryType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.PayerConstant;
import olivecrypto.imps.msg.RemitterType;
import olivecrypto.imps.msg.ReqBeneDetails;
import olivecrypto.imps.util.BeneProp;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Util;

public class ReqBeneDetailsBuilder {

	
	ReqBeneDetails reqBene = new ReqBeneDetails();

	public static ReqBeneDetailsBuilder create() {
		return new ReqBeneDetailsBuilder();

	}

	public ReqBeneDetailsBuilder setHeadType(String orgId, String bankcode) {
		HeadType head = new HeadType();
		head.setVer(BeneProp.HEAD_VER);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(orgId);
		head.setMsgId(Util.getBankMessageId(bankcode));
		head.setProdType(BeneProp.HEAD_PRODTYPE);
		reqBene.setHead(head);
		return this;
	}

	public ReqBeneDetailsBuilder setTxn(String txnid, String subProdType, String firornot) {
		PayTrans txn = new PayTrans();
		txn.setId(txnid);
		txn.setType(PayConstant.FETCH_DETAILS);
		txn.setSubProdType(BeneProp.subProdType.equals(subProdType) ? subProdType : BeneProp.subProdType);
		txn.setInitiationMode(firornot.equalsIgnoreCase("Y") ? "12" : "00");
		reqBene.setTxn(txn);
		return this;

	}

	public ReqBeneDetailsBuilder setRemitter(String remittername, String remmiterType, String acquirerid,
			String bankcode) {
		RemitterType remitter = new RemitterType();
		remitter.setAddr(acquirerid + "@" + bankcode);
		remitter.setName(remittername);
		if ("ENTITY".equalsIgnoreCase(remmiterType)) {
			remitter.setType(PayerConstant.ENTITY.name());
		} else {
			remitter.setType(PayerConstant.PERSON.name());
		}
		reqBene.setRemitter(remitter);
		return this;
	}

	public ReqBeneDetailsBuilder setBeneFiciary(String beneAccNo, String beneIfsc) {
		BeneficiaryType bene = new BeneficiaryType();
		AccountType accountType = new AccountType();
		List<Detail> listDetails = accountType.getDetail();
		Detail acdt = new Detail();
		acdt.setName(AccountDetailType.ACNUM);
		acdt.setValue(beneAccNo);
		listDetails.add(acdt);
		Detail ifscdt = new Detail();
		ifscdt.setName(AccountDetailType.IFSC);
		ifscdt.setValue(beneIfsc);
		listDetails.add(ifscdt);
		bene.getAc().add(accountType);
		reqBene.setBeneficiary(bene);
		return this;

	}

	public ReqBeneDetails build() {
		return reqBene;
	}
}
