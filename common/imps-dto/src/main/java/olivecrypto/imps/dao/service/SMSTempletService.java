package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.SMSTemplet;

public interface SMSTempletService {
    //axis
	SMSTemplet findBySourceAndMessagekey(String source, String messagekey);
    //axis
	List<SMSTemplet> findAll();

	void save(SMSTemplet smsTem);
}
