package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.ExternalMessage;

public interface ExternalMessageService {
	//axis
	List<ExternalMessage> findAllMessages(String source);
    //axis
	ExternalMessage findMessage(String source, String key);

	void save(ExternalMessage exMsg);

}
