package olivecrypto.imps.bulkpayment.signers;

public interface Signer {

	public String signXML(String xmlDocument, boolean includeKeyInfo);
}
