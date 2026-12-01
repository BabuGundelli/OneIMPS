package olivecrypto.imps.dao.service;
 
import java.util.List;
 
import olivecrypto.imps.domain.NameEnqTranlog;
 
public interface NameEnqTranlogService {
	//axis
	NameEnqTranlog findByTxnid(String txnid);
	//axis
	void save(NameEnqTranlog enqTranlog);
	default NameEnqTranlog findByAcquirerIdAndRrnAndTranType(String acquirerId, String rrn, String tranType) {
		return null;
	}
 
	default NameEnqTranlog findByRrnAndAcquirerIdAndTranTypeInAndMessageType(String rrn, String acquirerId, List<String> tranTypes,
			String messageType) {
		return null;
	}
 
	default NameEnqTranlog findById(Long id) {
		return null;
	}
 }
 
 
