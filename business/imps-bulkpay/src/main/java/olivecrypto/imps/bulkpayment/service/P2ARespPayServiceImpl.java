package olivecrypto.imps.bulkpayment.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.api.PayRespData;
import olivecrypto.imps.bulkpayment.config.PropertyConfigurationService;
import olivecrypto.imps.bulkpayment.model.ResultCode;
import olivecrypto.imps.bulkpayment.repository.ResultCodeRepository;
import olivecrypto.imps.bulkpayment.repository.TranLogRepository;
import olivecrypto.imps.bulkpayment.vo.IMPSMessage;

import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetails;


@Service
public class P2ARespPayServiceImpl implements P2ARespPayService {
	
	Logger log = LoggerFactory.getLogger(this.getClass());	
	
//	@Autowired
//	LeasedMessageCache<TxnContext> cache;
	
	@Autowired
	MuxService mux;
	
	@Autowired
	ResultCodeRepository resultCodeRepo;
	
	@Autowired
	TranLogRepository tranLogOutwardRepo;
	
	@Autowired
	PropertyConfigurationService propertyConfig;

	@Override
	@Async(value ="inRespPay")
	public void processP2ARespPay(PayRespData respPay) {
		
		String txnId = respPay.getTxnid();
		log.info("{} - RespPay received, Updating TranLog for rrn :: {}", txnId, respPay.getRrn());
		respPay.getResponseBeneDetails().forEach(respBene -> {
			//updating tranLog after npci response
			 UpdateTranLog(respPay, respBene);
		});
		
		log.info("{} - RespPay received, PayRespData publishing to the MUX...... {}", txnId, respPay.getRrn());
				
		IMPSMessage<PayRespData> msg = new IMPSMessage<>(txnId, respPay);
//		msg.setRc(channelResp.getRc());
		mux.publish(msg);
		
	}
	
	private void UpdateTranLog(PayRespData respPay, ResponseBeneDetails responseBeneDetails) {
		
		try {
			String responseCode = responseBeneDetails.getRespCode();
			
			String beneName = null;
			String status;
			String failureReason;
			String txnId = respPay.getTxnid();
			Long seqNum = Long.valueOf(responseBeneDetails.getSeqNum());
			if (null != responseBeneDetails.getBeneName()) {
				beneName = responseBeneDetails.getBeneName();
			}
			
			ResultCode rc = resultCodeRepo.findByCode(responseBeneDetails.getRespCode());
			
			String responseDesc =  "";
			if(rc!=null && rc.getDescription()!=null ) {
				
				responseDesc = rc.getDescription();
			}
			
			if(responseBeneDetails.getRespCode().equals("00")) {
				status = "COMPLETED";
				responseCode = responseBeneDetails.getRespCode();
				failureReason = responseDesc;
			}else if(responseBeneDetails.getRespCode().equals("91")) {
				status = "COMPLETED";
				responseCode = responseBeneDetails.getRespCode();
				log.info("Deemed Reason:::{}",responseDesc);
				failureReason = responseDesc;
			}else {
				status = "COMPLETED";
				responseCode = responseBeneDetails.getRespCode();
				failureReason = responseDesc;
			}
			
			tranLogOutwardRepo.updateTranLog(failureReason, responseCode, status, beneName, txnId, seqNum);
			
		}catch (Exception e) {
			
			e.printStackTrace();
		}
	}

}
