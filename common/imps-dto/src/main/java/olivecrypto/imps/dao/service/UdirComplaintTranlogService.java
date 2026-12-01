package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.UdirComplaintTranlog;

public interface UdirComplaintTranlogService {
    //axis
	UdirComplaintTranlog findByOrgTxnid(String orgTxnid);
   //axis
	UdirComplaintTranlog findByTxnid(String txnid);
   //axis
	UdirComplaintTranlog findByCrn(String crn);
   //axis
	void save(UdirComplaintTranlog udirComTranlog);

}
