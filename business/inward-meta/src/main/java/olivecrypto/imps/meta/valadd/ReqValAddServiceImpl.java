package olivecrypto.imps.meta.valadd;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.domain.NameEnqTranlog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.msg.AddressType;
import olivecrypto.imps.service.CreateImpsDbService;
import olivecrypto.imps.service.ParameterCheckService;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.valadd.ReqValAddService;

@Service
@Slf4j
public class ReqValAddServiceImpl implements ReqValAddService {
	
	BankValAddService bankValAddService;
	
	PrepareValAddResponse prepareValAddResponse;
	
	CreateImpsDbService impsDbService;
	ParameterCheckService parameterCheckService;
	ReqValAddServiceImpl(BankValAddService bankValAddService, CreateImpsDbService impsDbService,ParameterCheckService parameterCheckService,
			PrepareValAddResponse prepareValAddResponse){
		this.bankValAddService = bankValAddService;
		this.impsDbService = impsDbService;
		this.parameterCheckService=parameterCheckService;
		this.prepareValAddResponse=prepareValAddResponse;
	}
	@Override
	public void process(ReqValAddData reqValAddData) {
		NameEnqTranlog enqTranlog=null;
		try {
			reqValAddData.impsReqTrace.addNewEntry("PROCESSING_NAMING_ENQUIRY");
			log.info("{} :: {} processing valadd request",reqValAddData.impsReqTrace.txnId,reqValAddData.impsReqTrace.apiName);
			String type = getType(reqValAddData);
			if(!StringUtils.hasText(type)) throw new IllegalArgumentException("Unexpected type: " + type);
			enqTranlog = impsDbService.create(reqValAddData);
			if(enqTranlog==null) return;
			
			switch (type) {
			case "P2P" : 
				reqValAddData.impsReqTrace.apiName="P2P-"+reqValAddData.getPayer().getDevice().getType();
				parameterCheckService.mmidCheck(reqValAddData);
				bankValAddService.processP2P(reqValAddData);
			break;
			case "P2A" :
				reqValAddData.impsReqTrace.apiName="P2A-"+reqValAddData.getPayer().getDevice().getType();
				parameterCheckService.ifscCheck(reqValAddData);
				bankValAddService.processP2A(reqValAddData);
			break;
			}
		}catch (IMPSException e) {
	    	log.warn("{} :: api : {} IMPSException in processAccountEnquiryResponse:{}", reqValAddData.impsReqTrace.custRefId, reqValAddData.impsReqTrace.apiName, e.getMessage());
	        String rc = e.getCode();
	        enqTranlog.setFailureReason(e.getDescription());
	        failWithRC(reqValAddData, rc);
	    } catch (Exception e) {
			log.error("{}::{} Exception while processing REQVALADD request:{}", reqValAddData.impsReqTrace.apiName, reqValAddData.impsReqTrace.txnId, e);
			reqValAddData.impsReqTrace.logTrace(e.getMessage(), IMPSReqTrace.PROCESS_END);
		}
	}
	String getType(ReqValAddData reqValAddData) {
		try {
			String payeeAddressType = reqValAddData.getPayee().getAcAddrType();
			String type ="";
			if (AddressType.valueOf(payeeAddressType) == AddressType.ACCOUNT) {
				type = "P2A";
				reqValAddData.impsReqTrace.addNewEntry("P2A NAMING ENQUIRY STARTED");
			}
			else if(AddressType.valueOf(payeeAddressType) == AddressType.MOBILE) {
				type = "P2P";
				reqValAddData.impsReqTrace.addNewEntry("P2P NAMING ENQUIRY STARTED");
			}
			else {
				log.info("{}::{} account type is not matched for val add request::{} ", reqValAddData.impsReqTrace.apiName, reqValAddData.impsReqTrace.txnId, payeeAddressType);
			}
			return type;
		} catch (Exception e) {
			log.error("{}::{} Exception while processing REQVALADD request:{}", reqValAddData.impsReqTrace.apiName, reqValAddData.impsReqTrace.txnId, e);
			
			return null;
		}
	}
	private void failWithRC(ReqValAddData data, String rc) {
        data.impsReqTrace.contextMap.put(ReqTraceFields.RC, rc);
        data.impsReqTrace.responsecode = rc;
        prepareValAddResponse.prepareRespValAdd(data);
    }
}
