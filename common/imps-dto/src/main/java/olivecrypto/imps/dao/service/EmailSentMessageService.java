package olivecrypto.imps.dao.service;

import olivecrypto.imps.domain.EmailSentMessage;

public interface EmailSentMessageService {

	void save(EmailSentMessage sentMessage);

	void update(EmailSentMessage sentMessage);
}
