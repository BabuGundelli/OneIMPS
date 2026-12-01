package olivecrypto.imps.service;

public interface LeaseExpiredListener<T> {

	void expired(T originalMessage);

}