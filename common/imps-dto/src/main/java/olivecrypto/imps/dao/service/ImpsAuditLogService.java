package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.ImpsAuditLog;

public interface ImpsAuditLogService {
	//axis
	ImpsAuditLog findByApi(String api);
	//axis
	void save(ImpsAuditLog auditLog);
}
