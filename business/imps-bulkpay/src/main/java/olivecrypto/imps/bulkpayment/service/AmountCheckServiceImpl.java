package olivecrypto.imps.bulkpayment.service;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.config.PropertyConfigurationService;
import olivecrypto.imps.bulkpayment.exception.IMPSResponseCode;

import olivecrypto.imps.bulkpayment.exception.ValidationException;

import olivecrypto.imps.bulkpayment.util.MoneyUtil;

@Service
public class AmountCheckServiceImpl implements AmountCheckService {

	Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	PropertyConfigurationService propertyConfig;

	public void amountLimitCheck(String channelName, BigDecimal amount, String requestId) throws ValidationException {
		String channelLimit = propertyConfig.getProperty("LIMITS", "CHANNEL_" + channelName);
		log.debug("{} - Checking amount limit where amount :: {}, channelLimit :: {} ", requestId, amount,
				channelLimit);

		if (channelLimit != null && !channelLimit.isEmpty()) {
			if (MoneyUtil.isGreaterThan(new BigDecimal(channelLimit), amount)) {
				throw new ValidationException(IMPSResponseCode.AMOUNT_LIMIT_EXCEEDED.getCode(),
						IMPSResponseCode.AMOUNT_LIMIT_EXCEEDED.getDesc());
			}
		}

		if (MoneyUtil.isEqualTo(BigDecimal.ZERO, amount)) {// should we check for this?? as less than 1
			throw new ValidationException(IMPSResponseCode.INVALID_AMOUNT.getCode(),
					IMPSResponseCode.INVALID_AMOUNT.getDesc());
		} else if (MoneyUtil.isLessThan(new BigDecimal("1"), amount)) {
			throw new ValidationException(IMPSResponseCode.INVALID_AMOUNT.getCode(),
					IMPSResponseCode.INVALID_AMOUNT.getDesc());
		} else {
			log.info("{} - Amount validate Successful for SeqId :: {}, where amount :: {}, channelLimit :: {} ",
					requestId, amount, channelLimit);
		}
	}

}
