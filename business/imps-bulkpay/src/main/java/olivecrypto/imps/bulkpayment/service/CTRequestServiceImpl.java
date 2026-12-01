package olivecrypto.imps.bulkpayment.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.apache.commons.lang.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.CheckStatusOutward;
import olivecrypto.imps.bulkpayment.model.RequestLog;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.repository.RequestLogRepository;
import olivecrypto.imps.bulkpayment.repository.TranLogRepository;
import olivecrypto.imps.bulkpayment.util.ResponseUtil;
import olivecrypto.imps.bulkpayment.vo.CTResponse;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiResponse;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;
import olivecrypto.imps.bulkpayment.api.ChkTxnReqData;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;

@Service
public class CTRequestServiceImpl implements CTRequestService {
	
	Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	RequestLogRepository RequestLogRepo;
	
	@Autowired
	TranLogRepository tranLogRepo;
	
	@Autowired
	XmlConverterService xmlConverterService;
	
	@Autowired
	EntityStanUtil entityStanUtil;
	
	@Autowired
	TranLogCreationService trLogCreationService;
	
	@Autowired
	ProcessBulkTransactionHandler processBulkTxnHandler;
	
	Date orgTxnDate = new Date();
	boolean isTimeOut = false;
	ChkTxnReqData chkTxnRequest;

	@Override
	@Async(value = "outReqChk")
	public void processCS(CheckStatusApiRequest ctApiRequest, DeferredResult<CheckStatusApiResponse<ResponseBeneDetailsP2A>> dr) {
		
		try {
			Optional<List<RequestLog>> byRequestId = RequestLogRepo.findByRequestId(ctApiRequest.getRequestId());
			
			byRequestId.orElseThrow(() -> {
			    logger.info("Invalid Request for RRN {}", ctApiRequest.getParentRRN());
			    return new ImpsException(IMPSResponseCode.INVALID_TRANSACTION.getCode(), IMPSResponseCode.INVALID_TRANSACTION.getDesc());
			});
			
			//TranLogOutward orgTranLog = tranLogRepo.findByRequestIdAndRemittorAccountNumberAndTranInfo(ctApiRequest.getRequestId(), ctApiRequest.getRemitterAccountNumber(), ctApiRequest.getChannelId(),"P2AB");
			Optional<List<TranLogOutward>> orgTranLogList = tranLogRepo.findByRequestIdAndRemittorAccountNumberAndTranChannel(ctApiRequest.getRequestId(), ctApiRequest.getRemitterAccountNumber(), ctApiRequest.getChannelId());
			
//			if(null == orgTranLog) {
//				logger.info("Txn not found in TranLog table for RRN :: {}", ctApiRequest.getParentRRN());
//				throw new ImpsException(IMPSResponseCode.INVALID_TRANSACTION.getCode(), IMPSResponseCode.INVALID_TRANSACTION.getDesc());
//			}

			
			List<TranLogOutward> beneficiaryList = new ArrayList<>();
			
			if(orgTranLogList.isPresent()) {
				 
				 String npciStan = entityStanUtil.getNPCINextStan();
				 logger.info("Generated Stan :: {}", npciStan);
				 List<TranLogOutward> list = orgTranLogList.get();
				 orgTranLogList.get().forEach(eachBene -> {
	
					 if("P2AB".equalsIgnoreCase(eachBene.getTranInfo())){
						 orgTxnDate = eachBene.getTxnDate();
						  chkTxnRequest =  xmlConverterService.createChkTxnRequest(eachBene, npciStan);
					 }else if("P2AO".equalsIgnoreCase(eachBene.getTranInfo())){
						 beneficiaryList.add(eachBene);
						 if(null == eachBene.getResponseCode() || "91".equalsIgnoreCase(eachBene.getResponseCode()))
							 isTimeOut = true; 
					 }
				 });
				 
				 trLogCreationService.prepareChkTxnLog(beneficiaryList);
			}else {
				logger.info("Txn not found in TranLog table for RRN :: {}", ctApiRequest.getParentRRN());
				throw new ImpsException(IMPSResponseCode.INVALID_TRANSACTION.getCode(), IMPSResponseCode.INVALID_TRANSACTION.getDesc());
			}
			
//			String npciStan = entityStanUtil.getNPCINextStan();
//			logger.info("Generated Stan :: {}", npciStan);
			
			//ChkTxnReqData chkTxnRequest = xmlConverterService.createChkTxnRequest(orgTranLog, npciStan);
			
			//trLogCreationService.prepareChkTxnLog(orgTranLog);
			
			boolean isSameDay = DateUtils.isSameDay(orgTxnDate, new Date());
			logger.info("isSame Day :: {}", isSameDay , "isTimeOut :: {} " + isTimeOut);
			if(isSameDay && isTimeOut) {
				
				processBulkTxnHandler.processChkTxn(beneficiaryList, ctApiRequest, chkTxnRequest, dr);	
			}else {
				logger.info("{} - ChkTxn is not as same day of original txn :: {}", ctApiRequest.getRequestId(), orgTxnDate);
			}
			
			
		}catch (ImpsException e) {
			logger.info("ImpsException occuring while processing ChkTxn request for requestId:: {}", ctApiRequest.getRequestId());
			logger.info("ImpsException :::: {} ", e.getMessage());
			CheckStatusApiResponse<ResponseBeneDetailsP2A> failureResponse = ResponseUtil.sendCheckStatusChannelResponse(ctApiRequest.getParentRRN(), ctApiRequest, null);
			dr.setResult(failureResponse);
		}catch (Exception e) {
			logger.info("Exception occuring while processing ChkTxn request for requestId:: {}", ctApiRequest.getRequestId());
			logger.info("ImpsException :::: {} ", e.getMessage());
			CheckStatusApiResponse<ResponseBeneDetailsP2A> failureResponse = ResponseUtil.sendCheckStatusChannelResponse(ctApiRequest.getParentRRN(), ctApiRequest, null);
			dr.setResult(failureResponse);
		}
	}

}
