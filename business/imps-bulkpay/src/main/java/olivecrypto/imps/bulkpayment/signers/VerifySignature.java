//package olivecrypto.imps.bulkpayment.signers;
//
//import java.io.FileInputStream;
//import java.io.StringReader;
//import java.security.PublicKey;
//import java.security.cert.Certificate;
//import java.security.cert.CertificateFactory;
//
//import javax.xml.crypto.dsig.XMLSignature;
//import javax.xml.crypto.dsig.XMLSignatureFactory;
//import javax.xml.crypto.dsig.dom.DOMValidateContext;
//import javax.xml.parsers.DocumentBuilderFactory;
//
//import org.w3c.dom.Document;
//import org.w3c.dom.NodeList;
//import org.xml.sax.InputSource;
//
//public class VerifySignature {
//	PublicKey publicKey;
//
//	public VerifySignature(String cer) throws Exception {
//		CertificateFactory certFact = CertificateFactory.getInstance("X509");
//		Certificate cert = certFact.generateCertificate(new FileInputStream(cer));
//		publicKey = cert.getPublicKey();
//	}
//
//	public boolean isXmlDigitalSignatureValid(String signedXml) throws Exception {
//		boolean validFlag = false;
//		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
//		dbf.setNamespaceAware(true);
//		Document doc = dbf.newDocumentBuilder().parse(new InputSource(new StringReader(signedXml)));
//
//		NodeList nl = doc.getElementsByTagNameNS(XMLSignature.XMLNS, "Signature");
//		if (nl.getLength() == 0) {
//			throw new Exception("No XML Digital Signature Found, document is discarded");
//		}
//		DOMValidateContext valContext = new DOMValidateContext(publicKey, nl.item(0));
//		XMLSignatureFactory fac = XMLSignatureFactory.getInstance("DOM");
//		XMLSignature signature = fac.unmarshalXMLSignature(valContext);
//		validFlag = signature.validate(valContext);
//		return validFlag;
//	}
//
//}