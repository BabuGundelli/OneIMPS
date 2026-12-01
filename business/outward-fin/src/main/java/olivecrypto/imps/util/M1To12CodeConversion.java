package olivecrypto.imps.util;

import java.util.Arrays;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.service.PropertyService;

@Component
@Slf4j
public class M1To12CodeConversion {
	PropertyService propertyService;

	public M1To12CodeConversion(PropertyService propertyService) {
		this.propertyService = propertyService;
	}

	public String m1To12RcChanges(String remitterIfsc, IMPSReqTrace req, String rc) {
		try {
			String responseconfig = propertyService.findBySourceAndPropertyName("m1.to.12.enable", "outward").getPropertyValue();
			String ifsccodes = propertyService.findBySourceAndPropertyName("m1.to.12.enable", "ifsccodes").getPropertyValue();
			if (StringUtils.hasText(ifsccodes)) {
				boolean respcodechanges = org.springframework.util.StringUtils.hasText(responseconfig)&& Boolean.parseBoolean(responseconfig);
				if (respcodechanges) {
					if (remitterIfsc != null && Arrays.stream(ifsccodes.split(",")).map(String::trim).anyMatch(remitterIfsc::equalsIgnoreCase)) {
						rc = ResultCode.INVALID_TRANSACTION;
					}else {
						log.info("{}::{} remitterIfsc not matched with Db Ifsc :{} ",req.apiName, req.txnId,remitterIfsc);
					}
				} else {
					log.info("{}::{} M1 to 12 change disabled :{}",req.apiName, req.txnId,respcodechanges);
				}
			} else {
				log.info("{}::{} ifsccodes not configured for M1 to 12 disabled ",req.apiName, req.txnId);
			}

		} catch (Exception e) {
			log.error("{}::{} Exception while m1 to 12 rc changes details:{}", req.apiName, req.txnId, e);
		}
		return rc;
	}

}
