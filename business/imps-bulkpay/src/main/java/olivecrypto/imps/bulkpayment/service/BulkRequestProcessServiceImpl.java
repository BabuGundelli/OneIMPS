package olivecrypto.imps.bulkpayment.service;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.api.PayReqData;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.model.TranLogOutward;
import olivecrypto.imps.bulkpayment.util.ReqUtil;
import olivecrypto.imps.bulkpayment.util.ResponseUtil;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentResponse;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;
import olivecrypto.imps.bulkpayment.vo.Result;
import olivecrypto.imps.bulkpayment.web.service.RemitterDetails;

@Service
public class BulkRequestProcessServiceImpl implements BulkRequestProcessService {
	
	Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
	RequestLogService requestLogService;
	
	@Autowired
	EntityStanUtil entityStanUtil;
	
	@Autowired
	XmlConverterService xmlConverterService;
	
	@Autowired
	TranLogCreationService tranLogCreationService;
	
	@Autowired
	ProcessBulkTransactionHandler processBulkTxnHandler;
	
	@Autowired
	RemitterDetails remitterDetails;
	
	@Override
	@Async(value = "outReqPay")
	public void processBulkRequest(PaymentRequest paymentRequest, DeferredResult<PaymentResponse<ResponseBeneDetailsP2A>> result) {
		logger.info("{} - Process Payment Request >>>", paymentRequest.getRequestId());
		List<TranLogOutward> tranLog = null;
		 Result resultLog = null;
		try {
			
		 resultLog = requestLogService.prepareRequestLog(paymentRequest);
		 
		 if(null == resultLog.getValidationSuccessVo()){
			 throw new ImpsException(IMPSResponseCode.TIMEOUT.getCode(), IMPSResponseCode.TIMEOUT.getDesc());
		 }
		
		String npciStan = entityStanUtil.getNPCINextStan();
		logger.info("Generated Stan :: {}", npciStan);
		
		PayReqData payReqData = xmlConverterService.createPayReqDataObj(paymentRequest, npciStan, ReqUtil.getRrn(npciStan), resultLog);
		TranLogOutward tranLogForCbsReq = tranLogCreationService.prepareTranLogForCbsReq(payReqData, paymentRequest, resultLog);
		tranLog = tranLogCreationService.prepareTranLogOutwardwithPayReqData(payReqData, paymentRequest, tranLogForCbsReq);
		
		RemitterVo remiVo = remitterDetails.getRemiDetails(paymentRequest);
		
		processBulkTxnHandler.process(paymentRequest, tranLog, tranLogForCbsReq, payReqData, remiVo, resultLog.getValidationFailVo(), result);
		
		}catch (ImpsException impsEx) {
			logger.info("ImpsException occur while processing the txn for reqId :: {} ",paymentRequest.getRequestId());
			impsEx.printStackTrace();
			PaymentResponse<ResponseBeneDetailsP2A> sendChannelResponse = ResponseUtil.sendJsonResponse(null, null, null, paymentRequest, null);
			result.setResult(sendChannelResponse);
		}catch (Exception e) {
			logger.info("Exception occur while processing the txn for reqId :: {} ",paymentRequest.getRequestId());
			e.printStackTrace();
			
			PaymentResponse<ResponseBeneDetailsP2A> sendChannelResponse = ResponseUtil.sendJsonResponse(null, null, null, paymentRequest, null);
			result.setResult(sendChannelResponse);
		}
		
		
	}

}
