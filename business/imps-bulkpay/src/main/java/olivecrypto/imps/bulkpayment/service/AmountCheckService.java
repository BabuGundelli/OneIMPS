package olivecrypto.imps.bulkpayment.service;

import java.math.BigDecimal;
import olivecrypto.imps.bulkpayment.exception.ValidationException;

public interface AmountCheckService {
	
	public void amountLimitCheck(String channelName, BigDecimal amount, String requestId) throws ValidationException;
}
