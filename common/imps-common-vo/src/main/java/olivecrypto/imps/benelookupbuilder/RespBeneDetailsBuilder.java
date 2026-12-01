package olivecrypto.imps.benelookupbuilder;

import org.springframework.util.StringUtils;

import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.RespBeneDetails;
import olivecrypto.imps.msg.RespType;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.util.BeneProp;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Util;

public class RespBeneDetailsBuilder {
	RespBeneDetails respBene = new RespBeneDetails();

	public static RespBeneDetailsBuilder create() {
		return new RespBeneDetailsBuilder();
	}

	public RespBeneDetailsBuilder setHeadType(String orgId, String bankcode) {
		HeadType head = new HeadType();
		head.setVer(BeneProp.HEAD_VER);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(orgId);
		head.setMsgId(Util.getBankMessageId(bankcode));
		head.setProdType(BeneProp.HEAD_PRODTYPE);
		respBene.setHead(head);
		return this;
	}

	public RespBeneDetailsBuilder setTxn(String txnid, String subProdType, String firornot) {
		PayTrans txn = new PayTrans();
		txn.setId(txnid);
		txn.setSubProdType(BeneProp.subProdType);
		txn.setType(PayConstant.FETCH_DETAILS);
		txn.setInitiationMode(firornot.equalsIgnoreCase("Y") ? "12" : "00");
		respBene.setTxn(txn);
		return this;

	}

	public RespBeneDetailsBuilder setResponse(String benename, String error) {
		RespType bene =new RespType();
		if (!("000".equalsIgnoreCase(error) || "00".equalsIgnoreCase(error))) {
			bene.setErrCode(error);
			bene.setResp(ResultType.FAILURE.name());
		} else {
			bene.setResp(ResultType.SUCCESS.name());
			bene.setBeneName(StringUtils.hasText(benename) ? benename : "");
		}
		respBene.setResp(bene);
		return this;
	}

	public RespBeneDetails build() {
		return respBene;
	}

}