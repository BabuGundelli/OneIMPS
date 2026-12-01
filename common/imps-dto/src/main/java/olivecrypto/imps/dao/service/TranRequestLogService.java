package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.TranRequestLog;

public interface TranRequestLogService {
	//axis
	void save(TranRequestLog trLog);
	//axis
	TranRequestLog findByRequestId(String requestId);
	
	default TranRequestLog findByRequestIdAndServiceProviderId(String requestId, String serviceProviderId) {
		return null;
	}

	default void update(TranRequestLog log) {
		
	}
	
	default void saveAll(List<TranRequestLog> log) {
		
	}
}
