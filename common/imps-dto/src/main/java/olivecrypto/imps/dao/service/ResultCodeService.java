package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.ResultCode;

public interface ResultCodeService {
	//axis
	ResultCode findResultCode(String resultCode);

	void save(ResultCode rsCode);
}
