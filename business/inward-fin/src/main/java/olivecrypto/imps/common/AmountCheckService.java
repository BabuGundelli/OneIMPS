package olivecrypto.imps.common;

import org.springframework.stereotype.Service;

import olivecrypto.imps.data.ReqPayData;
import olivecrypto.imps.exception.IMPSException;
import olivecrypto.imps.util.ResultCode;

@Service
public class AmountCheckService {
	
	public void amountCheck(ReqPayData data) throws IMPSException {
		var amount = data.getAmountInPaisa();
		if (Integer.valueOf(amount) == 0 && Integer.valueOf(amount) < 100) {
			throw new IMPSException(ResultCode.INVALID_TXN_AMOUNT, "INVALID_TXN_AMOUNT");
		}
		data.impsReqTrace.addNewEntry("AMOUNT_CHECKED");
	}
}
