package olivecrypto.imps.metaservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.benelookup.RespBeneDetailsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.RespBeneDetailsData;
import olivecrypto.imps.data.RespListAccPvdData;
import olivecrypto.imps.data.RespValAddData;
import olivecrypto.imps.meta.RespListAccProviderService;
import olivecrypto.imps.meta.RespValAddService;
import olivecrypto.imps.msg.RespBeneDetails;
import olivecrypto.imps.msg.RespListAccPvd;
import olivecrypto.imps.msg.RespValAdd;

@Service
public class MetaRespService {
	
	private Logger log=LoggerFactory.getLogger(this.getClass());
	
	@Autowired(required = false)
	RespValAddService respValAddService;
	
	@Autowired(required = false)
	RespBeneDetailsService respBeneDetailsService;
	
	@Autowired(required=false)
	RespListAccProviderService respListAccProviderService;
	
	public void processRespValAdd(RespValAdd resp, IMPSReqTrace impsReqTrace) {
		log.info("{} :: {} processRespValAdd ",resp.getTxn().getId(),resp.getTxn().getType().name());
		RespValAddData data=new RespValAddData(resp, impsReqTrace);
		respValAddService.process(data);
	}

	@Async
	public void process(RespBeneDetails respBeneDetails, IMPSReqTrace impsReqTrace) {
		
		log.info("{} :: {} processRespBeneDetails ",impsReqTrace.txnId,impsReqTrace.apiName);
		RespBeneDetailsData data=new RespBeneDetailsData(respBeneDetails, impsReqTrace);
		respBeneDetailsService.process(data);
	}

	@Async
	public void process(RespListAccPvd respListAccPvd, IMPSReqTrace impsReqTrace) {
		log.info("{} :: {} processing ListAccProvider Response",impsReqTrace.txnId,impsReqTrace.apiName);
		RespListAccPvdData data=new RespListAccPvdData(respListAccPvd, impsReqTrace);
		respListAccProviderService.process(data);
	}
//	@Async
//	public void process(ReqHbt reqHbt, IMPSReqTrace impsReqTrace) {
//		RespHbt respHbt = new RespHbt();
//
//		respHbt.setHead(MessageUtil.getRespHead(orgId, bankCode));
//		respHbt.setTxn(reqHbt.getTxn());
//		respHbt.setResp(new RespType());
//		respHbt.getResp().setResult(ResultType.SUCCESS.toString());
//		respHbt.getResp().setReqMsgId(reqHbt.getHead().getMsgId());
//
//		impsConnector.sendRespHbt(respHbt);
//		}
	
}
