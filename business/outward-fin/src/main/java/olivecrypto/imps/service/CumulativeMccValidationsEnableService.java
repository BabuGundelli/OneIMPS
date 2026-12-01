package olivecrypto.imps.service;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.dao.service.CumulativeLimitsService;
import olivecrypto.imps.dao.service.CumulativeMccsService;
import olivecrypto.imps.data.service.PropertyService;
import olivecrypto.imps.domain.CumulativeMccs;
import olivecrypto.imps.domain.TranLog;

@Service
@Slf4j
public class CumulativeMccValidationsEnableService {

	PropertyService propertyService;
	CumulativeMccsService cumulativeMccsService;
	CumulativeLimitsService cumulativeLimitsService;

	public CumulativeMccValidationsEnableService(PropertyService propertyService,
			CumulativeMccsService cumulativeMccsService, CumulativeLimitsService cumulativeLimitsService) {
		this.propertyService = propertyService;
		this.cumulativeMccsService = cumulativeMccsService;
		this.cumulativeLimitsService = cumulativeLimitsService;
	}

	public boolean cumulativeMccValidations(TranLog tranLog) {
		boolean mccEnableDisable = false;
		try {
			String cumulativeMccConfig = propertyService.findBySourceAndPropertyName("CumulativeLimits", "CumulativeMccTableCheck").getPropertyValue();
			boolean cumulativeMcc = StringUtils.hasText(cumulativeMccConfig)&& Boolean.parseBoolean(cumulativeMccConfig);
			if (cumulativeMcc) {
				CumulativeMccs cumulatveMcc = cumulativeMccsService.findByMcc(tranLog.getMcc());
				if (cumulatveMcc != null) {
					mccEnableDisable = true;
				} else {
					log.info("Entry Not available in tbl_cumulative_mcc for txnid:{} So Skipping Cumulative Limits for mcc :{}",tranLog.getTxnid(),tranLog.getMcc());
					mccEnableDisable = false;
				}
			} else {
				log.info("tbl_cumulative_mcc table level check Disabled for mcc:{} for txnid:{}",tranLog.getMcc(),tranLog.getTxnid());
				mccEnableDisable = false;
			}
		} catch (Exception e) {
			log.error("{}:error while processing the cumulative limts for transaction details:{}",tranLog.getTxnid(), e);
		}
		return mccEnableDisable;

	}

}
