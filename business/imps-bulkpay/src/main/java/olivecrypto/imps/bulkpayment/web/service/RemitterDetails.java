package olivecrypto.imps.bulkpayment.web.service;

import org.springframework.stereotype.Service;

import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.RemitterVo;

@Service
public class RemitterDetails {
	
	public RemitterVo getRemiDetails(PaymentRequest paymentRequest) {
		
		RemitterVo remiVo = new RemitterVo();
		remiVo.setCustomerId(paymentRequest.getCustId());
		remiVo.setAccountNumber(paymentRequest.getRemitterAccNo());
		remiVo.setIfsc(paymentRequest.getRemitterIFSC());
		remiVo.setMobileNumber(paymentRequest.getRemitterMobNo());
		remiVo.setName(paymentRequest.getRemitterName());
		return remiVo;
	}
}
