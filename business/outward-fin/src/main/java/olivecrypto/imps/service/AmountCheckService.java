package olivecrypto.imps.service;

import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.domain.TranLog;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ResultCode;

@Service
@Slf4j
public class AmountCheckService {

	public void amountCheck(TranLog tranLog) throws IMPSException {
		Integer amount = tranLog != null ? tranLog.getAmount() : null;
		if (amount == null || amount == 0 || amount < 100) {
			throw new IMPSException(amount == null || amount == 0 ? ResultCode.INVALID_AMOUNT_TXN :ResultCode.INVALID_TXN_AMOUNT,
					amount == null || amount == 0 ? "INVALID AMOUNT" : "TRANSACTION AMOUNT LESS THAN RS 1");
		}
	}

}
