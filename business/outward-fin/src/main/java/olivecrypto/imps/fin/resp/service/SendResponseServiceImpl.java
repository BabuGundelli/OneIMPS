package olivecrypto.imps.fin.resp.service;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.TransactionDetailsVo;
import olivecrypto.imps.dao.service.CumulativeLimitsService;
import olivecrypto.imps.dao.service.CumulativeMccsService;
import olivecrypto.imps.dao.service.TranLogService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CumulativeLimits;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.service.CumulativeMccValidationsEnableService;
import olivecrypto.imps.service.SendResponseService;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;


@Service
@Slf4j
public class SendResponseServiceImpl implements SendResponseService {

	@Value("${cummulative.npcienable:true}")
	boolean npciEnable;
	
	TranLogService tranLogService;
	PropertyService propertyService;
	CumulativeLimitsService cumulativeLimitsService;
	CumulativeMccsService cumulativeMccsService;
	CumulativeMccValidationsEnableService cumulativeMccValidationsEnableService;
	
	
	public SendResponseServiceImpl(TranLogService tranLogService, PropertyService propertyService,
			CumulativeLimitsService cumulativeLimitsService, CumulativeMccsService cumulativeMccsService,
			CumulativeMccValidationsEnableService cumulativeMccValidationsEnableService, Gson gson) {
		this.tranLogService = tranLogService;
		this.propertyService = propertyService;
		this.cumulativeLimitsService = cumulativeLimitsService;
		this.cumulativeMccsService = cumulativeMccsService;
		this.cumulativeMccValidationsEnableService = cumulativeMccValidationsEnableService;
		
	}
	
	@Override
	public void logOutGoingResponse(IMPSReqTrace trace) {
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
		String authCode =(String)trace.contextMap.get("AUTHCODE");
		String rc = (String) trace.contextMap.get(ReqTraceFields.RC);
		Object accTypeObj = trace.contextMap.get(ReqTraceFields.BENEFICIARYACCTYPE);
		String beneficiaryAccType = accTypeObj != null ? accTypeObj.toString() : null;	
		if (authCode != null)
			tranLog.setAuthcode(authCode);
		String accTypeChangesConfig = propertyService.findBySourceAndPropertyName("account.type.validations.enable", "outward.fin").getPropertyValue();
		boolean accTypeChanges = StringUtils.hasText(accTypeChangesConfig)&& Boolean.parseBoolean(accTypeChangesConfig);
		if (accTypeChanges) {
			if (beneficiaryAccType != null)
				tranLog.setBeneficiaryacctype(beneficiaryAccType);
		} else {
			log.warn("{}::{} Acc Type Validations Disbaled :{} as of now for Outward, so Beneficairy AccType not Storing",tranLog.getTxnid(), trace.apiName, accTypeChanges);
		}
		tranLogService.save(tranLog);
		
		boolean enable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName("cumulativelimits", "enable").getPropertyValue());
		/*
		 * cumulative enable/disable feature
		 */
		if (!(enable&&npciEnable)) {
			log.warn("{}::{} Cummulative NPCI feature disabled..Cumulative enable:{}, Cumulative npciEnable:{}",trace.apiName,tranLog.getTxnid(),enable,npciEnable);
			trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
			return;
		}
		
		if ("P2AO".equals(tranLog.getTraninfo()) || "P2PO".equals(tranLog.getTraninfo())) {
			log.info("{}:Updating Response Codes based on respcode:{}, TranInfo:{}", tranLog.getTxnid(),tranLog.getResponsecode(), tranLog.getTraninfo());
			if (cumulativeMccValidationsEnableService.cumulativeMccValidations(tranLog)) {
				cumulativeLimits(tranLog, rc);
			}
		}
		trace.contextMap.put(ReqTraceFields.TRANLOG, tranLog);
	}

	public void cumulativeLimits(TranLog tranLog, String rc) {
		CumulativeLimits cumulativeLimits = cumulativeLimitsService.findByAccountnumber(tranLog.getRemittoraccountnumber());
	    if (cumulativeLimits != null) {
	    	log.info("{}:Record Available with RemitterAccNumb:{} in tbl_cumulative_limits",tranLog.getTxnid(),tranLog.getRemittoraccountnumber());
	        Type type = new TypeToken<List<TransactionDetailsVo>>() {}.getType();
	        List<TransactionDetailsVo> transactionDetailsList =GsonUtil.getGson().fromJson(cumulativeLimits.getTxndata(), type);
	        TransactionDetailsVo rrndata = transactionDetailsList.stream()
	            .filter(txn -> tranLog.getRrn().equals(txn.rrn))
	            .findFirst()
	            .orElse(null);
	        log.info("{}:Data Available in tbl_cumulative_limits with RemitterAccountNumber:{}",tranLog.getTxnid(),tranLog.getRemittoraccountnumber());
	        if (rrndata != null) {
	        	if(ResultCode.APPROVED.equals(rc)){ 
	        		log.info("{}:Updating Success Status in tbl_cumulative_limits for rc:{}",tranLog.getTxnid(),rc);
	        		rrndata.status=ReqTraceFields.SUCCESS;
	        	}else if(!(ResultCode.TIMEOUT.equals(rc) && ResultCode.APPROVED.equals(rc))){
	        		log.info("{}:Updating Failure Status in tbl_cumulative_limits for rc:{}",tranLog.getTxnid(), rc);
	        		rrndata.amount=new BigDecimal(0);
	        		rrndata.status=ReqTraceFields.FAILURE;
	        	}
	        	rrndata.rc = rc;
	            String updatedTxndataJson = Log.toJson(transactionDetailsList);
	            log.info("{}:Data before Updating in tbl_cumulative_limits  For Remitter AccountNumber:{}",tranLog.getTxnid(),tranLog.getRemittoraccountnumber());
	            cumulativeLimits.setTxndata(updatedTxndataJson);
	            cumulativeLimitsService.save(cumulativeLimits);
	        } 
	    }
	}

}
