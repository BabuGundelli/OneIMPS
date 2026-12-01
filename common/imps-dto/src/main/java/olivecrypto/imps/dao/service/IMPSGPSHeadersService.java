package olivecrypto.imps.dao.service;

import java.util.List;
import olivecrypto.imps.domain.IMPSGPSHeaders;

public interface IMPSGPSHeadersService {
	IMPSGPSHeaders findByClientIdAndClientKey(String clientId, String clientKey);
	List<IMPSGPSHeaders> findAll();
}
