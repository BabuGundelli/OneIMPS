package olivecrypto.imps.config;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.StringReader;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

import javax.xml.XMLConstants;
import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMValidateContext;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

public class VerifySignature {
	PublicKey publicKey;

	public VerifySignature(String cer) throws CertificateException, FileNotFoundException, IOException  {
		if(cer==null || cer.isEmpty()) return;
		try (FileInputStream is = new FileInputStream(cer)) {
	        CertificateFactory certFact = CertificateFactory.getInstance("X.509");
	        Certificate cert = certFact.generateCertificate(is);
	        publicKey = cert.getPublicKey();
	    }
	}
	
	public boolean isXmlDigitalSignatureValid(String signedXml) throws Exception {
		boolean validFlag = false;
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		dbf.setNamespaceAware(true);
		dbf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
		dbf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
		dbf.setFeature("http://xml.org/sax/features/external-general-entities",false);
		dbf.setFeature("http://xml.org/sax/features/external-parameter-entities",false);
		dbf.setValidating(false); // Enable DTD validation (optional, if you want DTD validation)
		dbf.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, ""); // Disable external DTDs (optional)
		
		Document doc = dbf.newDocumentBuilder().parse(new InputSource(new StringReader(signedXml)));

		NodeList nl = doc.getElementsByTagNameNS(XMLSignature.XMLNS, "Signature");
		if (nl.getLength() == 0) {
			throw new Exception("No XML Digital Signature Found, document is discarded");
		}
		DOMValidateContext valContext = new DOMValidateContext(publicKey, nl.item(0));
		XMLSignatureFactory fac = XMLSignatureFactory.getInstance("DOM");
		XMLSignature signature = fac.unmarshalXMLSignature(valContext);
		validFlag = signature.validate(valContext);
		return validFlag;
	}


}
