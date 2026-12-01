package olivecrypto.imps.dao.service;

import java.util.Date;
import java.util.List;

import olivecrypto.imps.domain.APITraceLog;

public interface APITraceLogService {

	//axis
	APITraceLog findByTxnid(String txnid);
	//axis
	APITraceLog findByServeripport(String serveripport);
	//axis
	void save(APITraceLog apiTraceLog);
	//axis
	List<APITraceLog> findByApinameAndTxnidAndTxndate(List<String> apinameList ,String txnid,Date txndate);
	
}
