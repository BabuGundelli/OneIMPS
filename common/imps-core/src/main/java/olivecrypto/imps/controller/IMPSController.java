package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Log;

public class IMPSController {
	protected Logger logger = LoggerFactory.getLogger("IMPSXML");
	protected Ack getAck(HeadType head, String info) {
		Ack ack = new Ack();
		ack.setApi(info);
		ack.setErr("");
		ack.setReqMsgId(head.getMsgId());
		ack.setTs(DateUtil.getDate().toString());
		logger.info("ack sending to npci::{}", Log.toJson(ack));
		return ack;
	}
	protected olivecrypto.imps.udir.Ack getAck(olivecrypto.imps.udir.HeadType head, String info) {
		olivecrypto.imps.udir.Ack ack = new olivecrypto.imps.udir.Ack();
		ack.setApi(info);
		ack.setErr("200");
		ack.setReqMsgId(head.getMsgId());
		ack.setTs(DateUtil.getDate().toString());
		logger.info("ack sending to npci::{}", Log.toJson(ack));
		return ack;
	}

}
