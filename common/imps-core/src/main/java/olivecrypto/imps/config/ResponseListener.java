package olivecrypto.imps.config;


public interface ResponseListener<T> {

	void responseReceived(T resp);
	
	void expired();

}