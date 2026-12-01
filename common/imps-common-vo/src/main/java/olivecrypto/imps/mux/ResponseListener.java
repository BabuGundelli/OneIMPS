package olivecrypto.imps.mux;
public interface ResponseListener<T> {

	void responseReceived (Message<T> resp);
    void expired ();
}