package olivecrypto.imps.meta.valadd;

import java.util.List;
import java.util.UUID;

import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.Txn;
import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.ListedAccountType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.RespTypeValAddr;
import olivecrypto.imps.msg.RespValAdd;
import olivecrypto.imps.msg.builder.MessageBuilderException;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;
import olivecrypto.imps.util.Util;

public class RespValAddBuilder {

	private RespValAdd respValAdd = new RespValAdd();

	public static RespValAddBuilder create() {
		return new RespValAddBuilder();
	}

	public RespValAddBuilder withHead(String bankCode, String orgId) {
		HeadType head = new HeadType();
		head.setVer(IMPSConstants.version);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(orgId);
		head.setMsgId(bankCode + UUID.randomUUID().toString().replaceAll("-", ""));
		head.setProdType(IMPSConstants.ProdType);
		respValAdd.setHead(head);
		return this;
	}

	public RespValAddBuilder withTxn(Txn txn) {
		PayTrans payTrans = new PayTrans();
		payTrans.setId(txn.getId());
		payTrans.setNote(txn.getNote());
		payTrans.setCustRef(txn.getCustRef());
		payTrans.setRefId(txn.getRefId());
		payTrans.setRefUrl(IMPSConstants.refurl);
		payTrans.setTs(DateUtil.getDate().toString());
		payTrans.setType(PayConstant.NAME_ENQ);
		payTrans.setInitiationMode(txn.initiationMode != null ? txn.initiationMode : IMPSConstants.INITIATIONMODE);
		if (txn.getPurpose() != null)
			payTrans.setPurpose(txn.getPurpose());
		if (txn.getRefCategory() != null)
			payTrans.setRefCategory(txn.getRefCategory());
		respValAdd.setTxn(payTrans);
		return this;
	}

	public RespValAddBuilder withResp(ReqValAddData reqValAddData,String rc, String beneacno, String benename) {
		RespTypeValAddr respType = new RespTypeValAddr();
		AddressType ac = AddressType.valueOf(reqValAddData.getPayee().getAcAddrType());
		List<Detail> detail = reqValAddData.reqValAdd.getPayee().getAc().getDetail();
		respType.setReqMsgId(reqValAddData.getHead().getMsgId());
		String approvalNum = Util.generateRandomString(6);
		if ("00".equals(rc)) {
			respType.setResult("SUCCESS");
		    respType.setApprovalNum(approvalNum);
			respType.setMaskName(benename);
			
		} else {
			respType.setResult("FAILURE");
			respType.setErrCode(rc);
		}
		respType.setCode(reqValAddData.getPayee().getCode());
		if (ac.equals(AddressType.MOBILE)) {
			respType.setAcNum(beneacno);
			String ifsc = getAccountDetails(detail, AccountDetailType.MOBNUM);
			respType.setIFSC(ifsc);

		} else {
			String acno = getAccountDetails(detail, AccountDetailType.ACNUM);
			respType.setAcNum(acno);
			String ifsc = getAccountDetails(detail, AccountDetailType.IFSC);
			respType.setIFSC(ifsc);
		}
		String accType = reqValAddData.payee.actype;
		accType = accType != null ? accType : ListedAccountType.SAVINGS.name();
		respType.setAccType(ListedAccountType.valueOf(accType));
		respType.setType("PERSON");
		respValAdd.setResp(respType);
		return this;
	}

	public static String getAccountDetails(List<Detail> details, AccountDetailType accountDetailType) {
		for (Detail detail : details) {
			if (detail.getName().equals(accountDetailType)) {
				return detail.getValue();
			}
		}
		return null;
	}

	public RespValAdd build() throws MessageBuilderException {
		if (respValAdd.getHead() == null || respValAdd.getResp() == null || respValAdd.getTxn() == null) {
			throw new MessageBuilderException("Unable to create Name Enquiry. Invalid Request prepared ");
		}
		return respValAdd;
	}
}