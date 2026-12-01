package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.ExternalResultCode;
import olivecrypto.imps.domain.ResultCode;

public interface ExternalResultCodeService {
	//ubi
	ExternalResultCode findById(String id);
	
	ExternalResultCode findByIrc(ResultCode irc);

	ExternalResultCode findByRrc(ResultCode rrc);

	void save(ExternalResultCode resultCode);

	void update(ExternalResultCode resultCode);
	//ubi
	List<ExternalResultCode> findAll();
}
