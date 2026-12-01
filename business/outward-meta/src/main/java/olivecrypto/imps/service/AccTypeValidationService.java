package olivecrypto.imps.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.dao.service.AccountsTypeConfigService;
import olivecrypto.imps.domain.AccountsTypeConfig;
import olivecrypto.imps.util.ReqTraceFields;

@Component
public class AccTypeValidationService {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	AccountsTypeConfigService accountsTypeConfigService;
	
	public AccTypeValidationService(AccountsTypeConfigService accountsTypeConfigService) {
		this.accountsTypeConfigService=accountsTypeConfigService;
	}

	public String accountTypeValidations(String schemeType, IMPSReqTrace reqTrace) {
		try {
			log.info("{} :: {} start AccountTypeValidations", reqTrace.apiName, reqTrace.txnId);
			if (StringUtils.hasText(schemeType) && schemeType.trim().length() > 3) {
				schemeType = schemeType.substring(0, 3);
				log.info("{}::{} SchemeType:{} Received from CBS for Account Type Validations", reqTrace.txnId,reqTrace.apiName, schemeType);
				AccountsTypeConfig accconfig = accountsTypeConfigService.findBySchemetype(schemeType);
				if (accconfig != null) {
					log.info("{} ::{} Configured Acc Type:{} in tbl_accounts_configuration ", reqTrace.txnId,reqTrace.apiName, accconfig.getAccounttype());
					return accconfig.getAccounttype();
				} else {
					log.info("{}::{}SchemaType Not Available in the tbl_accounts_configuration table for SchemeType:{} so AccType Setting as SAVINGS",
							reqTrace.txnId, reqTrace.apiName, schemeType);
					return ReqTraceFields.SAVINGS;
				}
			} else {
				log.info("{}::{} SchemeType not Received from CBS so, AccType Setting as SAVINGS", reqTrace.txnId,reqTrace.apiName);
				return ReqTraceFields.SAVINGS;
			}
		} catch (Exception e) {
			log.error("{} :: {} Exception while accountTypeValidations", reqTrace.apiName, reqTrace.txnId);
			return null;
		}
	}
}
