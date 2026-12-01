package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.ServiceCharge;

public interface ServiceChargeService {
	ServiceCharge findByMspId(String mspId);

	//ServiceCharge findByMspIdAndIpAddress(String mspId, String ipAddress);

	ServiceCharge findByMobileNoAndMmid(String mobileNo, String mmid);

	ServiceCharge findByToAmountAndMspId(long toAmount, String mspId);

	ServiceCharge findByToAmountAndMspIdAndTxnType(long toAmount, String mspId, String txnType);

	ServiceCharge findByToAmountAndMobileNoAndMmid(long toAmount, String mobileNo, String mmid);

	void save(ServiceCharge charge);

	void update(ServiceCharge charge);
}

