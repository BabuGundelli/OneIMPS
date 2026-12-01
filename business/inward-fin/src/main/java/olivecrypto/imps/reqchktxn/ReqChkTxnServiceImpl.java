package olivecrypto.imps.reqchktxn;



import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.CreateTranLogAutoService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.InwardUtil;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.ReqChkTxnData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.domain.TranLogAuto;
import olivecrypto.imps.inwardpayservice.ReqChkTxnService;
import olivecrypto.imps.msg.PayConstant;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class ReqChkTxnServiceImpl implements ReqChkTxnService {
	
	InwardCheckStatus inwardCheckStatus;

	InwardUdirCheckStatus inwardUdirCheckStatus;
	
	TranLogService tranLogService;
	
	InwardUtil inwardUtil;
	
	PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService;
	
	CreateTranLogAutoService createTranLogAutoService;
	
	ImpsProperties impsProperties;
	
	PropertyService propertyService;
	
	public ReqChkTxnServiceImpl(@Nullable InwardCheckStatus inwardCheckStatus, @Nullable InwardUdirCheckStatus inwardUdirCheckStatus, ImpsProperties impsProperties, PropertyService propertyService,
			TranLogService tranLogService, PrepareAndSendRespChkTxnService prepareAndSendRespChkTxnService, InwardUtil inwardUtil, CreateTranLogAutoService createTranLogAutoService) {
		this.inwardCheckStatus = inwardCheckStatus;
		this.inwardUdirCheckStatus = inwardUdirCheckStatus;
		this.tranLogService = tranLogService;
		this.prepareAndSendRespChkTxnService = prepareAndSendRespChkTxnService;
		this.inwardUtil = inwardUtil;
		this.createTranLogAutoService = createTranLogAutoService;
		this.impsProperties = impsProperties;
		this.propertyService = propertyService;
	}

	@Override
	public void processReqChkTxn(ReqChkTxnData data, IMPSReqTrace impsReqTrace) {
		var reqTrace = data.impsReqTrace;
		String type = data.getTxn().getType().toUpperCase();
		reqTrace.apiName = reqTrace.apiName+"_"+type+"_"+data.payer.getDevice().getType();
		if (PayConstant.AUTOUPDATE.name().equalsIgnoreCase(type) || PayConstant.DISPUTE_STATUS_CHK.name().equalsIgnoreCase(type) || PayConstant.AUTO_UPDATE_STATUS_CHK.name().equalsIgnoreCase(type)) {
			TranLogAuto tranLogAuto = createTranLogAutoService.logUdirReqInTranLogAuto(data.txn, data.amountInPaisa, reqTrace);
			data.impsReqTrace.contextMap.put("TRANLOG_AUTO", tranLogAuto);
			inwardUdirCheckStatus.processAutoUpdateStatusCheck(data);
			return;
		}
		TranLog prevTranLog=null;
        try {
            String[] tranTypeList  = {"45", "48"}; 
            prevTranLog = tranLogService.getTranLog(data.txn.custRef, data.payer.device.cardAccIdCode, data.payer.device.cardAccTrId, tranTypeList);
            if (prevTranLog == null) {
                log.info("{} ::{} TranLog not found so, stop processing", data.impsReqTrace.apiName, data.impsReqTrace.txnId);
                reqTrace.addNewEntry(IMPSReqTrace.PROCESS_END);
                return;
            }
            String status = prevTranLog.getResponsecode();
            String rc=null;
			if(status!=null && ResultCode.TXN_SUCESS.equals(status)){
				rc = ResultCode.TXN_SUCESS;
			}
			if(status==null || ResultCode.TIMEOUT.equals(status)){
				rc = ResultCode.TIMEOUT;//Could
			}else if(status!=null&&(!ResultCode.TXN_SUCESS.equals(status))){
				rc = ResultCode.ORIGINALTXN_FAILED;
			}
            data.impsReqTrace.contextMap.put(ReqTraceFields.BENEACCOUNT, prevTranLog.getCreditaccountnumber());
            String sourceIpSavingEnabled = propertyService.findBySourceAndPropertyName("inward.checkstatus","source.ip.saving.enabled").getPropertyValue();
			if ("true".equalsIgnoreCase(sourceIpSavingEnabled)) {
				String ip= StringUtils.hasText(prevTranLog.getSourceIp()) ? prevTranLog.getSourceIp():prevTranLog.getServerIp() ;
	        	if(!ip.equalsIgnoreCase(inwardUtil.getServerIpPort())) {
	        		if(StringUtils.hasText(prevTranLog.getSourceIp())) {
	            prevTranLog.setSourceIp(prevTranLog.getSourceIp() + "," + inwardUtil.getServerIpPort());
	        		}
	        		else {
	        			prevTranLog.setServerIp(ip + "," + inwardUtil.getServerIpPort());
	        		}
	        	}
			}
        	data.impsReqTrace.contextMap.put(ReqTraceFields.TRANLOG, prevTranLog);
            if (rc !=null && !ResultCode.ISSUER_INOPERATIVE.equals(rc)) {
            	reqTrace.contextMap.put(ReqTraceFields.RC, rc);
                prepareAndSendRespChkTxnService.prepareRespChkTxn(data);
                return;
            }
            inwardCheckStatus.processReqChkTxn(data);
        }catch (Exception e) {
            log.error("Exception while processing ReqChkTxn: {}", e.getMessage());
        }
	}
	
	@Override
	public void processUdirReqChkTxn(ReqChkTxnData data, IMPSReqTrace impsReqTrace) {
		try {
			data.impsReqTrace.apiName = data.impsReqTrace.apiName + data.getTxn().getType() +"_"+data.payer.getDevice().getType();
			TranLogAuto tranLogAuto = createTranLogAutoService.logUdirReqInTranLogAuto(data.txn, data.amountInPaisa, impsReqTrace);
			data.impsReqTrace.contextMap.put("TRANLOG_AUTO", tranLogAuto);
			inwardUdirCheckStatus.processUdirDisputeReqChktxn(data);
		}catch(Exception e) {
			log.error("{}::{} Exception in udirCheckStatus::{}", data.impsReqTrace.txnId, data.impsReqTrace.apiName, e);
			data.impsReqTrace.logTrace(e.getMessage());
		}
	}
}
