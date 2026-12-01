package olivecrypto.imps.dao.service;

import java.util.Date;

import olivecrypto.imps.domain.MerchantPaymentStatus;

public interface MerchantPaymentStatusService {
    //axis
	MerchantPaymentStatus getByPolicyNoAmount(String policyNo, String amount, Date date);
    //axis
	MerchantPaymentStatus getByPremium(String policyNo, String amount, String status);

	void save(MerchantPaymentStatus merPaymentStatus);

	void update(MerchantPaymentStatus merPaymentStatus);
}
