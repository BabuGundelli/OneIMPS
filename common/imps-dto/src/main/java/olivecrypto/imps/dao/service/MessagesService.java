package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.Messages;

public interface MessagesService {
	Messages findById(Long id);

	void save(Messages msg);

	void update(Messages msg);
	// PNB
	default Messages findByGroupAndName(String source, String key) {
		return null;
	}
}
