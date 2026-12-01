package olivecrypto.imps.config;

public interface Signer {

	public String signXML(String xmlDocument, boolean includeKeyInfo);
}
