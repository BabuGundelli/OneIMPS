package olivecrypto.imps.bulkpayment.util;

import java.util.List;

import org.npci.upi.schema.Ack;
import org.npci.upi.schema.ErrorMessage;
import org.npci.upi.schema.HeadType;
import org.npci.upi.schema.PayerConstant;

public class MessageUtil {
	public static Ack getAck(String msgId, String api, List<ErrorMessage> list) {
		Ack ack = new Ack();
		ack.setReqMsgId(msgId);
		ack.setTs(DateUtil.getDate().toString());
		ack.setApi(api);

		if (list != null && !list.isEmpty()) {
			ack.setErr("01");
			ack.getErrorMessages().addAll(list);
		}

		return ack;
	}
	public static HeadType getRespHead(String orgId, String bankCode) {
		HeadType head = new HeadType();
		head.setVer(MessageConstants.HEAD_VER);
		head.setTs(DateUtil.getDate().toString());
		head.setOrgId(orgId);
		head.setMsgId(Util.getBankMessageId(bankCode));
		head.setProdType("IMPS");
		return head;
	}
	
	public static PayerConstant getEntityType(String mcc) {
	//	return PayerConstant.ENTITY;
		if(mcc.equals("4814")) {
			return PayerConstant.PERSON;
		}
		else if(mcc.equals("4513")) {
			return PayerConstant.ENTITY;
		}
		else if(mcc.equals("4512")) {
			return PayerConstant.ENTITY;
		}
		else if(mcc.equals("6010")) {
			return PayerConstant.ENTITY;
		}
		else if(mcc.equals("4829")) {
			return PayerConstant.PERSON;
		}
		else if(mcc.equals("6011")) {
			return PayerConstant.PERSON;
		}
		else if(mcc.equals("6012")) {
			return PayerConstant.PERSON;
		}
		else {
			return PayerConstant.PERSON;
		}
		
	}
	
	
}
