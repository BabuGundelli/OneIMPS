package olivecrypto.imps.meta.valadd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.google.gson.Gson;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.config.ImpsProperties;
import olivecrypto.imps.connector.ImpsConnector;
import olivecrypto.imps.dao.service.NameEnqTranlogService;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.msg.Ack;
import olivecrypto.imps.msg.ListedAccountType;
import olivecrypto.imps.msg.RespValAdd;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class PrepareValAddResponseImpl implements PrepareValAddResponse {

	String valAddSavingEnabled;  
	
	@Autowired
	PropertyService propertyService;
	
	@PostConstruct
	public void init() {
		valAddSavingEnabled=propertyService.findBySourceAndPropertyName("valadd.saving.enabled", "enable").getPropertyValue();
	}
	
	Gson json = new Gson();
	ImpsConnector impsConnector;
	NameEnqTranlogService enqTranlogService;
	private final ImpsProperties impsProperties;
	public PrepareValAddResponseImpl(ImpsProperties impsProperties, NameEnqTranlogService enqTranlogService, ImpsConnector impsConnector) {
		this.impsProperties=impsProperties;
		this.impsConnector = impsConnector;
		this.enqTranlogService = enqTranlogService;
	}
	
	@Override
	public void prepareRespValAdd(ReqValAddData reqValAddData) {
		try {
			
			String beneName = (String) reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.BENENAME);
			String rc = reqValAddData.impsReqTrace.responsecode;
			storingNamingEnqLog(reqValAddData, beneName, rc);
			reqValAddData.impsReqTrace.addNewEntry(IMPSReqTrace.PREPARE_RESPONSE);
			reqValAddData.impsReqTrace.addNewEntry("RESPVALADD PREPERATION STARTED");
			RespValAdd respvalAdd = RespValAddBuilder.create()
					.withHead(impsProperties.bankCode(), impsProperties.orgId())
					.withTxn(reqValAddData.getTxn())
					.withResp(reqValAddData, rc, reqValAddData.payee.acnum, beneName)
					.build();
			reqValAddData.impsReqTrace.addNewEntry("RESPVALADD PREPERATION END ");
			Ack ack = impsConnector.sendRespValAdd(respvalAdd);
			log.info("{} ::{} Received Ack from the NPCI for naming enquiry response::{}", reqValAddData.impsReqTrace.apiName, reqValAddData.impsReqTrace.txnId, json.toJson(ack));
			reqValAddData.impsReqTrace.logTrace(json.toJson(ack), IMPSReqTrace.RECEIVED_ACK);
		} catch (Exception e) {
			log.error("{}::{} Exception while processing REQVALADD request:{}", reqValAddData.impsReqTrace.apiName, reqValAddData.impsReqTrace.txnId, e);
			//TODO Need to Add Trace log here.
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

	private void storingNamingEnqLog(ReqValAddData reqValAddData, String beneName, String rc) {
		
		try {
			NameEnqTranlog tranlog = (NameEnqTranlog)reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.NAMEENQTRANLOG);
			String beneAcNum=(String) reqValAddData.impsReqTrace.contextMap.get("BENE_ACNUM");
			String cbsAuxRc = (String) reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.CBSRESPONSE);
			String cbsMuxName = (String) reqValAddData.impsReqTrace.contextMap.get(ReqTraceFields.TARGETMUX);
			if(cbsMuxName!=null) {
				tranlog.setCbsMuxName(cbsMuxName);
			}
			if(ResultCode.APPROVED.equals(rc)) {
				tranlog.setResponseCode(ResultCode.APPROVED);
				tranlog.setAuxrc(cbsAuxRc);
				tranlog.setBeneficiaryacctype(reqValAddData.payee.actype!=null?reqValAddData.payee.actype:ListedAccountType.SAVINGS.name());
				tranlog.setStatus("COMPLETED");
				if(tranlog.getBeneName()==null && StringUtils.hasText(beneName)) {
					tranlog.setBeneName(beneName);
				}
				
				if(tranlog.getBeneAccountNumber()==null && StringUtils.hasText(beneAcNum)) {
					tranlog.setBeneAccountNumber(beneAcNum);
				}
			}
			else if(!ResultCode.ISSUER_INOPERATIVE.equals(rc)) {
				tranlog.setResponseCode(rc);
				tranlog.setStatus("FAILURE");
			}
			else {
				tranlog.setStatus(rc);
				tranlog.setStatus("PENDING");
			}
			if(cbsAuxRc!=null)tranlog.setAuxrc(cbsAuxRc);
			tranlog.setResponseCode(rc);
			if(StringUtils.hasText(valAddSavingEnabled) && "true".equalsIgnoreCase(valAddSavingEnabled)) {
				enqTranlogService.save(tranlog);
			}
		} catch (Exception e) {
			log.error("Exception in storing NameTranlog Table txnid:{} details:{}",reqValAddData.getTxn().id ,e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}

}
