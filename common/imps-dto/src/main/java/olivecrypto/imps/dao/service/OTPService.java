package olivecrypto.imps.dao.service;

import java.util.Date;
import java.util.List;

import olivecrypto.imps.domain.OTP;

public interface OTPService {
	List<OTP> findByMobileNumberAndStatusAndExpireDate(String mobileNumber, String status, Date expireDate);

	List<OTP> findByMobileNumberAndMmidAndStatusAndExpireDate(String mobileNumber, String mmid, String status, Date expireDate);

	public OTP findById(Long id);

	void save(OTP otp);

	void update(OTP otp);
}
