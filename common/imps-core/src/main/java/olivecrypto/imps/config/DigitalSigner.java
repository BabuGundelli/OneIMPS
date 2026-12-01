package olivecrypto.imps.config;
 
import java.io.FileInputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.KeyException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Collections;

import javax.xml.crypto.dsig.CanonicalizationMethod;
import javax.xml.crypto.dsig.DigestMethod;
import javax.xml.crypto.dsig.Reference;
import javax.xml.crypto.dsig.SignatureMethod;
import javax.xml.crypto.dsig.SignedInfo;
import javax.xml.crypto.dsig.Transform;
import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMSignContext;
import javax.xml.crypto.dsig.keyinfo.KeyInfo;
import javax.xml.crypto.dsig.keyinfo.KeyInfoFactory;
import javax.xml.crypto.dsig.keyinfo.KeyValue;
import javax.xml.crypto.dsig.spec.C14NMethodParameterSpec;
import javax.xml.crypto.dsig.spec.TransformParameterSpec;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
 
public class DigitalSigner implements Signer {
 
    private static final String MEC_TYPE = "DOM";
    private static final String WHOLE_DOC_URI = "";
 
    private PrivateKey privateKey;
    private X509Certificate certificate;
 
    // 🔹 New constructor for PEM files
    public DigitalSigner(String  keyPemPath, String certPemPath) {
        try {
            this.privateKey = loadPrivateKey(keyPemPath);
            this.certificate = loadCertificate(certPemPath);
        } catch (Exception e) {
            throw new RuntimeException("Could not load PEM key/certificate", e);
        }
    }
 
    // Old JKS constructor (kept for backward compatibility)
    public DigitalSigner(String keyStoreFile, char[] keyStorePassword, String alias) {
        throw new UnsupportedOperationException("JKS loading not supported in PEM mode");
    }
 
    public String signXML(String xmlDocument, boolean includeKeyInfo) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            Document inputDocument = dbf.newDocumentBuilder()
                    .parse(new InputSource(new StringReader(xmlDocument)));
            Document signedDocument = sign(inputDocument, includeKeyInfo);
            signedDocument.setXmlStandalone(true);
 
            // Convert Document to String
            StringWriter stringWriter = new StringWriter();
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer trans = tf.newTransformer();
            trans.transform(new DOMSource(signedDocument), new StreamResult(stringWriter));
            return stringWriter.getBuffer().toString();
        } catch (Exception e) {
            throw new RuntimeException("Error while digitally signing the XML document", e);
        }
    }
 
    private Document sign(Document xmlDoc, boolean includeKeyInfo) throws Exception {
        XMLSignatureFactory fac = XMLSignatureFactory.getInstance(MEC_TYPE);
 
        Reference ref = fac.newReference(
                WHOLE_DOC_URI,
                fac.newDigestMethod(DigestMethod.SHA256, null),
                Collections.singletonList(fac.newTransform(Transform.ENVELOPED, (TransformParameterSpec) null)),
                null, null
        );
 
        SignedInfo sInfo = fac.newSignedInfo(
                fac.newCanonicalizationMethod(CanonicalizationMethod.INCLUSIVE, (C14NMethodParameterSpec) null),
                fac.newSignatureMethod(SignatureMethod.RSA_SHA256, null),
                Collections.singletonList(ref)
        );
 
        KeyInfo kInfo = null;
        if (includeKeyInfo) {
            kInfo = getKeyInfo(fac, certificate.getPublicKey());
        }
 
        DOMSignContext dsc = new DOMSignContext(privateKey, xmlDoc.getDocumentElement());
        XMLSignature signature = fac.newXMLSignature(sInfo, kInfo);
        signature.sign(dsc);
 
        Node node = dsc.getParent();
        return node.getOwnerDocument();
    }
 
    private KeyInfo getKeyInfo(XMLSignatureFactory xmlSigFactory, PublicKey publicKey) throws KeyException {
        KeyInfoFactory keyInfoFact = xmlSigFactory.getKeyInfoFactory();
        KeyValue keyValue = keyInfoFact.newKeyValue(publicKey);
        return keyInfoFact.newKeyInfo(Collections.singletonList(keyValue));
    }
 
    // --- 🔹 Helpers to load PEM ---
    private PrivateKey loadPrivateKey(String pemPath) throws Exception {
        String key = new String(Files.readAllBytes(Paths.get(pemPath)));
        key = key.replace("-----BEGIN PRIVATE KEY-----", "")
                 .replace("-----END PRIVATE KEY-----", "")
                 .replaceAll("\\s", "");
        byte[] decoded = Base64.getDecoder().decode(key);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePrivate(spec);
    }
 
    private X509Certificate loadCertificate(String pemPath) throws Exception {
        try (FileInputStream in = new FileInputStream(pemPath)) {
            CertificateFactory factory = CertificateFactory.getInstance("X.509");
            return (X509Certificate) factory.generateCertificate(in);
        }
    }
}