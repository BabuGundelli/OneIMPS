package olivecrypto.imps.serviceImpl;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.google.gson.reflect.TypeToken;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.TransactionDetailsVo;
import olivecrypto.imps.dao.service.CumulativeLimitsService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CumulativeLimits;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.service.CummulativeLimitService;
import olivecrypto.imps.service.CumulativeMccValidationsEnableService;
import olivecrypto.imps.util.GsonUtil;
import olivecrypto.imps.util.OutwardUtil;
import olivecrypto.imps.util.ResultCode;
/*
 * This class is used to validate the cumulativeLimits enable or not.If enable then check the cumulativeLimitMCC enable or not
 * if it is enable then validating the limits and updating the cumulativelimit table.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CummulativeLimitServiceImpl implements CummulativeLimitService {

	private static final String SOURCE = "CumulativeLimits";
	private final CumulativeLimitsService cumulativeLimitsService;
	private final PropertyService propertyService;
	private final CumulativeMccValidationsEnableService cumulativeMccValidationsEnableService;
	private final OutwardUtil outwardUtil;
	Boolean enable;	

	@Override
	public void cummulativeValidation(TranLog tranLog, IMPSReqTrace trace) throws IMPSException {
		enable = Boolean.parseBoolean(propertyService.findBySourceAndPropertyName(SOURCE, "enable").getPropertyValue());
		//if cumulative limits is not enable then return without doing anything
		if (!enable) {
			log.warn("{}::{} Cumulative limits disabled :{} ",trace.apiName,tranLog.getTxnid(),enable);
			return;
		}
		
		if (Boolean.TRUE.equals(cumulativeMccValidationsEnableService.cumulativeMccValidations(tranLog))) {
			String errorCode = cumulativeLimtValidations(tranLog);
			if (StringUtils.hasText(errorCode)) {
				trace.addNewEntry("CUMMULATIVE_VALIDATION_FAILED");
				log.warn("{}::{} Cumulative limit validation failed with errorCode:{}" ,trace.apiName,trace.txnId, errorCode);
				throw new IMPSException(errorCode,"CUMMULATIVE LIMITS FAILURE");
			}
		}
		trace.addNewEntry("CUMMULATIVELIMITS_VALIDATED");
	}

	private String cumulativeLimtValidations(TranLog tranLog) {
		try {
			Type type = new TypeToken<ArrayList<TransactionDetailsVo>>() {
			}.getType();
			// Fetch existing cumulative limits data for the remitter account number
			CumulativeLimits cumulativeLimits = cumulativeLimitsService
					.findByAccountnumber(tranLog.getRemittoraccountnumber());
			if (cumulativeLimits != null) {
				ArrayList<TransactionDetailsVo> TxndataList = GsonUtil.getGson().fromJson(cumulativeLimits.getTxndata(),
						type);
				BigDecimal totalAmount = new BigDecimal(tranLog.getAmount());
				long failureCount = 0;
				log.debug("{}: Failure Count:{} from tbl_cumulative_limits", tranLog.getTxnid(), failureCount);
				Iterator<TransactionDetailsVo> iterator = TxndataList.iterator();
				while (iterator.hasNext()) {
					TransactionDetailsVo txndetails = iterator.next();
					Date date = new Date();
					SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy h:mm:ss a");
					Date txnDate = sdf.parse(txndetails.txnDate);
					long timeDifference = TimeUnit.MILLISECONDS.toHours(date.getTime() - txnDate.getTime());
					if (timeDifference > 24) {
						iterator.remove();
					}
					if (timeDifference < 24 && ResultCode.APPROVED.equals(txndetails.rc)
							|| ResultCode.TIMEOUT.equals(txndetails.rc)) {
						totalAmount = totalAmount.add(txndetails.amount);
					}
					String errorCodes = propertyService.findBySourceAndPropertyName(SOURCE, "ErrorCodes")
							.getPropertyValue();
					if (StringUtils.hasText(errorCodes) && Arrays.asList(errorCodes.split(",")).contains(txndetails.rc)
							&& timeDifference < 24) {
						failureCount++;
					}
				}
				// Save updated data
				cumulativeLimits.setTxndata(GsonUtil.getGson().toJson(TxndataList));
				cumulativeLimitsService.save(cumulativeLimits);
				String cumulativeFailureCount = propertyService.findBySourceAndPropertyName(SOURCE, "FailureCount")
						.getPropertyValue();
				if (failureCount >= Long.parseLong(cumulativeFailureCount)) {
					String cumulativeFailureCountDecline = propertyService
							.findBySourceAndPropertyName(SOURCE, "FailureCount_ErrorCode").getPropertyValue();
					log.warn("{}:Cumulative Failure Count Exceeded for RemitterAccNumber:{} So Declining with R96",
							tranLog.getTxnid(), outwardUtil.maskAccountNumber(tranLog.getRemittoraccountnumber()));
					return cumulativeFailureCountDecline;
				}
				String cumulativeAmount = propertyService.findBySourceAndPropertyName(SOURCE, "AmountLimit")
						.getPropertyValue();
				if (totalAmount.compareTo(new BigDecimal(cumulativeAmount)) > 0) {
					String cumulativeAmountDecline = propertyService
							.findBySourceAndPropertyName(SOURCE, "AmountLimit_ErrorCode").getPropertyValue();
					log.warn("{}:Cumulative Amount Limits Exceeded for RemitterAccNumber:{} So Declining with RM2",
							tranLog.getTxnid(), outwardUtil.maskAccountNumber(tranLog.getRemittoraccountnumber()));
					return cumulativeAmountDecline;
				}
			}
			log.debug("{}: Cumulative Limits Not Exceeded for AccountNumber::{}", tranLog.getTxnid(),
					outwardUtil.maskAccountNumber(tranLog.getRemittoraccountnumber()));
		} catch (Exception e) {
			log.error("{}:Exception while cummulatives validations error:{}", tranLog.getTxnid(), e);
		}
		return null;

	}
	
	/**
	 * This Cumulative update method will use for UBI
	 * */
	@Override
	public void updateCumulativeLimits(TranLog tranLog, String rc, IMPSReqTrace impsReqTrace) {
	    try {
	    	if (!enable) {
				return;
			}
	        CumulativeLimits cumulativeLimits = cumulativeLimitsService.findByAccountnumber(tranLog.getRemittoraccountnumber());
	        List<TransactionDetailsVo> transactionDetailsList = new ArrayList<>();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy h:mm:ss a", Locale.ENGLISH);
 
	        if (cumulativeLimits != null) {
	            Type type = new TypeToken<List<TransactionDetailsVo>>() {}.getType();
	            if (cumulativeLimits.getTxndata() != null && !cumulativeLimits.getTxndata().isEmpty()) {
	                transactionDetailsList = GsonUtil.getGson().fromJson(cumulativeLimits.getTxndata(), type);
	                log.debug("{}: Available TxnData:{} for Account Number:{}",tranLog.getTxnid(),
	                        GsonUtil.getGson().toJson(transactionDetailsList),tranLog.getRemittoraccountnumber());
	            }
	            // Remove transactions older than 24 hours
	            transactionDetailsList.removeIf(txn -> {
	                try {
	                    LocalDateTime txnDateTime = LocalDateTime.parse(txn.txnDate, formatter);
 
	                    Instant txnInstant = txnDateTime
	                            .atZone(ZoneId.systemDefault())
	                            .toInstant();
 
	                    long hours = Duration.between(txnInstant, Instant.now()).toHours();
	                    return hours > 24;
 
	                } catch (Exception e) {
	                    log.error("{} Exception while converting date error :{}", tranLog.getTxnid(), e.getMessage());
	                    return false;
	                }
	            });
 
	            TransactionDetailsVo targetTransaction = transactionDetailsList.stream()
	                    .filter(txn -> tranLog.getRrn().equals(txn.rrn))
	                    .findFirst()
	                    .orElse(null);
 
	            if (targetTransaction != null) {
	                targetTransaction.amount = BigDecimal.valueOf(tranLog.getAmount());
	                targetTransaction.rc = rc;
	            } else {
	                log.warn("{}::{} Record Not Available,So updating record with new Json", impsReqTrace.apiName, impsReqTrace.txnId);
	                TransactionDetailsVo txndata = new TransactionDetailsVo();
	                txndata.mccCode = tranLog.getMcc();
	                txndata.rrn = tranLog.getRrn();
	                txndata.txnDate = LocalDateTime.now().format(formatter);
	                txndata.amount = BigDecimal.valueOf(tranLog.getAmount());
	                txndata.rc = rc;
	                transactionDetailsList.add(txndata);
	            }
 
	            String updatedTxndataJson = GsonUtil.getGson().toJson(transactionDetailsList);
	            cumulativeLimits.setTxndata(updatedTxndataJson);
	            cumulativeLimitsService.save(cumulativeLimits);
 
	        } else {
	            log.warn("{} Record Not Available in tbl_cumulative_limits with Account Number:{} So inserting a new Record in tbl_cumulative_limits", tranLog.getTxnid(), tranLog.getRemittoraccountnumber());
	            CumulativeLimits cumulativelimit = new CumulativeLimits();
	            cumulativelimit.setAccountnumber(tranLog.getRemittoraccountnumber());
	            cumulativelimit.setMobilenumber(tranLog.getRemittorMobileNumber());
	            TransactionDetailsVo txndata = new TransactionDetailsVo();
	            txndata.mccCode = tranLog.getMcc();
	            txndata.rrn = tranLog.getRrn();
	            txndata.txnDate = LocalDateTime.now().format(formatter);
	            txndata.amount = BigDecimal.valueOf(tranLog.getAmount());
	            txndata.rc = rc;
	            transactionDetailsList.add(txndata);
	            String insertTxndataJson = GsonUtil.getGson().toJson(transactionDetailsList);
	            cumulativelimit.setTxndata(insertTxndataJson);
	            cumulativeLimitsService.save(cumulativelimit);
	            log.debug("{}: after saving in tbl_cumulative_limits Data :{} ", tranLog.getTxnid(),GsonUtil.getGson().toJson(cumulativelimit));
	        }
	    } catch (Exception e) {
	        log.error("{}::{} Exception occurred while processing cumulative amount limits::{}", impsReqTrace.apiName, impsReqTrace.txnId, e.getMessage(), e);
	    }
	}
}
