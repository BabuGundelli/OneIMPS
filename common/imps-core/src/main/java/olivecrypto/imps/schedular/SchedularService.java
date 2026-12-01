package olivecrypto.imps.schedular;

import java.util.Date;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.meta.ProcessAccPvdAck;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.HbtMsgType;
import olivecrypto.imps.msg.HeadType;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.msg.PayTrans;
import olivecrypto.imps.msg.ReqHbt;
import olivecrypto.imps.msg.ReqListAccPvd;
import olivecrypto.imps.util.DateUtil;
import olivecrypto.imps.util.IMPSConstants;
import olivecrypto.imps.util.Util;

@Service
@Slf4j
public class SchedularService {

	@Autowired
	ImpsConnector impsConnector;
	
	@Autowired(required = false)
	ProcessAccPvdAck accPvdAck;
	
	@Value("${listAccPvd.scheduler.enable:false}")
	boolean accPvdSchedulerEnabled;
	
	private final ImpsProperties impsProperties;
	
	public SchedularService(ImpsProperties impsProperties) {
		this.impsProperties=impsProperties;
	}
	
	
	public void reqHtbtoNPCI() {
		try {
			String messageId = Util.getBankMessageId(impsProperties.bankCode());
			String tid = Util.getBankTxnid(impsProperties.bankCode());

			Date d = new Date();
			String time = DateUtil.getDateTime(d, TimeZone.getTimeZone("IST"));
			String jd = DateUtil.getJulianDate(d);

			ReqHbt req = new ReqHbt();
			req.setHead(getHead(impsProperties.orgId(), DateUtil.getDate().toString(), messageId));
			req.setTxn(getPayTrans(tid, "ReqHbt", jd + time.substring(4, 6), impsProperties.refUrl()));
			req.setHbtMsg(new ReqHbt.HbtMsg());
			req.getHbtMsg().setType(HbtMsgType.ALIVE); 
			req.getHbtMsg().setValue("NA");

			impsConnector.sendReqHbt(req);
			
		} catch (Exception e) {
			log.error("Exception while hrtbt request scheduler details:{}", e);
		}
	}
	private HeadType getHead(String orgId, String ts, String msgId) {
		HeadType head = new HeadType();
		head.setVer(IMPSConstants.version);
		head.setTs(ts);
		head.setOrgId(orgId);
		head.setMsgId(msgId);
		head.setProdType(IMPSConstants.ProdType);
		return head;
	}
	
	private PayTrans getPayTrans(String txnId, String note, String refId, String defaultUrl) {
		PayTrans payTrans = new PayTrans();
		payTrans.setId(txnId);
		payTrans.setNote(note);
		payTrans.setTs(DateUtil.getDate().toString());
		payTrans.setRefId(refId);
		payTrans.setRefUrl(defaultUrl);
		payTrans.setType(PayConstant.HBT);
		return payTrans;
	}

	public void reqListAccPvd() {
		try {
			if (accPvdSchedulerEnabled) {
				Date d = new Date();
				String time = DateUtil.getDateTime(d, TimeZone.getTimeZone("IST"));
				String jd = DateUtil.getJulianDate(d);
				String messageId = Util.getBankMessageId(impsProperties.bankCode());
				String tid = Util.getBankTxnid(impsProperties.bankCode());
				ReqListAccPvd req = new ReqListAccPvd();
				req.setHead(getHead(impsProperties.orgId(), DateUtil.getDate().toString(), messageId));
				req.setTxn(getPayTrans(tid, "ReqListAccPvd", jd + time.substring(4, 6), impsProperties.refUrl()));
				req.getTxn().setType(PayConstant.LIST_ACC_PVD);
				Ack ack = impsConnector.sendReqListAccPvd(req);
				if (isNegativeAck(ack)) {
				    accPvdAck.processNegativeAck();
				}
			}else {
				log.info(" ReqListAccPvd requests to npci were disabled:{} in present server",accPvdSchedulerEnabled);
			}
		} catch (Exception e) {
			log.error("Exception in ReqListAccPvd :{}", e);
		}
	}

	private boolean isNegativeAck(Ack ack) {
		return ack == null || ack.getErr() != null || !CollectionUtils.isEmpty(ack.getErrorMessages());
	}
}
