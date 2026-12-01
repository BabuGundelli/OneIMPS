package olivecrypto.imps.bulkpayment.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Tuple;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import olivecrypto.imps.bulkpayment.api.BeneficiaryDetails;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;
import olivecrypto.imps.bulkpayment.exception.ImpsException;
import olivecrypto.imps.bulkpayment.exception.ValidationException;
import olivecrypto.imps.bulkpayment.model.RequestLog;
import olivecrypto.imps.bulkpayment.repository.RequestLogRepository;
import olivecrypto.imps.bulkpayment.util.MoneyUtil;
import olivecrypto.imps.bulkpayment.vo.BeneDetails;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.Result;

@Service
public class RequestLogService {
	
	Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Value("${remitter.ifsc}")
	String remitterIfsc;
	
	@Autowired
	RequestLogRepository requestLogRepo;
	
	@Autowired
	NbinValidationService nbinValidationService;
	
	@Autowired
	AmountCheckService amountCheckService;
	
	@Transactional("transactionManager")
	public Result prepareRequestLog(PaymentRequest paymentRequest) throws ValidationException {
		
		log.info("{} - Preparing Request Log >>> ",paymentRequest.getRequestId());
		List<RequestLog> reqLogList = new ArrayList<RequestLog>();
		
		BigDecimal totalAmount = BigDecimal.ZERO;
		
		Long count = 0L;
		
		List<BeneDetails> tempBeneDetails = paymentRequest.getBeneficiaryDetails();
		
		List<RequestLog> validationFailVo = null;
		
		for(BeneDetails beneDetails : tempBeneDetails) {
			
			RequestLog reqLog = new RequestLog();
			
			reqLog.setRequestId(paymentRequest.getRequestId());
			reqLog.setChannelId(paymentRequest.getChannelId());
			reqLog.setRemitterAccType(paymentRequest.getRemitterAcctype());
			reqLog.setRequestType(paymentRequest.getTxnType());
			reqLog.setRemitterAccNum(paymentRequest.getRemitterAccNo());
			reqLog.setRemitterIFSC(null != paymentRequest.getRemitterIFSC() ? paymentRequest.getRemitterIFSC() : remitterIfsc);
			reqLog.setRemitterMobNum(paymentRequest.getRemitterMobNo());
			reqLog.setRequestType(paymentRequest.getTxnType());
			
			reqLog.setAmount(MoneyUtil.toBigDecimalFromString(beneDetails.getAmount()));
			reqLog.setBeneAccNum(beneDetails.getBeneficiaryAccNo());
			reqLog.setBeneIfsc(beneDetails.getBeneficiaryIfsc());
			reqLog.setBeneAccType(null != beneDetails.getBeneficiaryAccType() ? beneDetails.getBeneficiaryAccType() : "");
			reqLog.setBeneName(null != beneDetails.getBeneficiaryName() ? beneDetails.getBeneficiaryName() : "");
			
			try {
				nbinValidationService.validateNbinorIFSC(beneDetails.getBeneficiaryIfsc());
				amountCheckService.amountLimitCheck(paymentRequest.getChannelId(), MoneyUtil.toBigDecimalFromString(beneDetails.getAmount()), paymentRequest.getRequestId());
				totalAmount = totalAmount.add(reqLog.getAmount());
				count ++;
			} catch (ValidationException ve) {
				
				reqLog.setResponseCode(ve.getCode());
				reqLog.setFailureReason(ve.getDesc());
				reqLog.setStatus("Failure");
				
				tempBeneDetails.remove(beneDetails);
				//setting the validation fail record
				validationFailVo.add(reqLog);
				
			}
			reqLogList.add(reqLog);
		}
		log.info("{} - Prepared Request Log >>> ",paymentRequest.getRequestId());
		 List<RequestLog> reqLogStoredData = requestLogRepo.saveAll(reqLogList);
		log.info("{} - Request Log Saved Successfully ",paymentRequest.getRequestId());
		System.out.println("total amount :: " + totalAmount);
		
		
		return new Result(tempBeneDetails, totalAmount, count, validationFailVo, reqLogStoredData);
	}

}
