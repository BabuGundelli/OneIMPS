package olivecrypto.imps.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.ReqHbt;
import olivecrypto.imps.msg.RespHbt;
import olivecrypto.imps.msg.RespType;
import olivecrypto.imps.msg.ResultType;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.Util;

@Service
public class HbtService {
	
	Logger logger = LoggerFactory.getLogger("IMPSXML");
	
	public final ImpsProperties impsProperties;
	ImpsConnector impsConnector;
	
	HbtService(ImpsConnector impsConnector, ImpsProperties impsProperties){
		this.impsConnector=impsConnector;
		this.impsProperties=impsProperties;
	}
	
	@Async
	public void reqHbt(ReqHbt req, IMPSReqTrace reqTrace) {
		try {
			RespHbt resp = new RespHbt();
			HeadType head = new HeadType();
			head.setVer("2.0");
			head.setTs(DateUtil.getDate().toString());
			head.setOrgId(impsProperties.orgId());
			head.setMsgId(Util.getBankMessageId(impsProperties.bankCode()));
			resp.setHead(head);
			resp.setTxn(req.getTxn());
			resp.setResp(new RespType());
			resp.getResp().setResult(ResultType.SUCCESS.name());
			resp.getResp().setReqMsgId(req.getHead().getMsgId());
			impsConnector.sendRespHbt(resp);
		} catch (Exception e) {
			logger.error("{}::{} Exception in Resphbt details::{}",reqTrace.apiName, reqTrace.txnId, e);
		}
	}
}
