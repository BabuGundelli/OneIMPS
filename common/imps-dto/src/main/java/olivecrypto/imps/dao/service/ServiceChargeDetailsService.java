package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.ServiceChargeDetails;

public interface ServiceChargeDetailsService {
    //axis but not in use
	ServiceChargeDetails findByMspId(String mspID);
    //axis but not in use
	ServiceChargeDetails findByMspIdAndSourceIp(String mspID, String sourceIp);
    //axis but not in use
	ServiceChargeDetails findByMobileNoAndMmid(String mobileNo, String mmid);
    //axis but not in use
	ServiceChargeDetails getServiceCharge(String txnAmount, String mspId);
    //axis
	ServiceChargeDetails getServiceChargeTxnType(String txnAmount, String mspId, String type);
    //axis but not in use
	ServiceChargeDetails getServiceChargeByMerchantMobileMmid(String txnAmount, String merchantMobileNo, String mmid);

	void save(ServiceChargeDetails scDetails);
}
