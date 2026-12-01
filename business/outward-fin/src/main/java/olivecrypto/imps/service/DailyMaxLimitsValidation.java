package olivecrypto.imps.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ReqTraceFields;
import olivecrypto.imps.util.ResultCode;
/*this class is used to validate the transaction amount against the NPCI-configured daily maximum limit before processing the transaction.
*If the transaction amount exceeds the daily limit, it throws an IMPSException with an 04 error message.
*/
@Service
@Slf4j
public class DailyMaxLimitsValidation {

	PropertyService propertyService;

	public DailyMaxLimitsValidation(PropertyService propertyService) {
		this.propertyService = propertyService;
	}

	public void validateDailyMaxLimits(IMPSReqTrace trace) throws IMPSException {
		TranLog tranLog = (TranLog) trace.contextMap.get(ReqTraceFields.TRANLOG);
		String dailyLimitCheck = propertyService.findBySourceAndPropertyName("NPCI", "dailyMaxLimitCheck").getPropertyValue();
		// Validate transaction amount against NPCI-configured daily maximum limit
		if (tranLog.getAmount() > Integer.parseInt(dailyLimitCheck)) {
			log.info("{}::{} Transaction amount:{} exceeded daily limit:{}", trace.txnId, trace.apiName,tranLog.getAmount(), dailyLimitCheck);
			throw new IMPSException(ResultCode.PERTXN_INVALID_TXN_AMOUNT, "TRANSACTION NOT ALLOWED");
		}
	}

}
