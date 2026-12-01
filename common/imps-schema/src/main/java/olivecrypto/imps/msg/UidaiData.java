
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for uidaiData complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="uidaiData"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;sequence&amp;gt;
 *         &amp;lt;element name="KycRes" type="{http://npci.org/upi/schema/}kycRes"/&amp;gt;
 *         &amp;lt;element name="TokenizeRes" type="{http://npci.org/upi/schema/}tokenizeRes"/&amp;gt;
 *       &amp;lt;/sequence&amp;gt;
 *       &amp;lt;attribute name="info" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="err" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="txn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "uidaiData", propOrder = {
    "kycRes",
    "tokenizeRes"
})
public class UidaiData {

    @XmlElement(name = "KycRes", required = true)
    protected KycRes kycRes;
    @XmlElement(name = "TokenizeRes", required = true)
    protected TokenizeRes tokenizeRes;
    @XmlAttribute(name = "info")
    protected String info;
    @XmlAttribute(name = "err")
    protected String err;
    @XmlAttribute(name = "txn")
    protected String txn;

    /**
     * Gets the value of the kycRes property.
     * 
     * @return
     *     possible object is
     *     {@link KycRes }
     *     
     */
    public KycRes getKycRes() {
        return kycRes;
    }

    /**
     * Sets the value of the kycRes property.
     * 
     * @param value
     *     allowed object is
     *     {@link KycRes }
     *     
     */
    public void setKycRes(KycRes value) {
        this.kycRes = value;
    }

    /**
     * Gets the value of the tokenizeRes property.
     * 
     * @return
     *     possible object is
     *     {@link TokenizeRes }
     *     
     */
    public TokenizeRes getTokenizeRes() {
        return tokenizeRes;
    }

    /**
     * Sets the value of the tokenizeRes property.
     * 
     * @param value
     *     allowed object is
     *     {@link TokenizeRes }
     *     
     */
    public void setTokenizeRes(TokenizeRes value) {
        this.tokenizeRes = value;
    }

    /**
     * Gets the value of the info property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInfo() {
        return info;
    }

    /**
     * Sets the value of the info property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInfo(String value) {
        this.info = value;
    }

    /**
     * Gets the value of the err property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getErr() {
        return err;
    }

    /**
     * Sets the value of the err property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setErr(String value) {
        this.err = value;
    }

    /**
     * Gets the value of the txn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTxn() {
        return txn;
    }

    /**
     * Sets the value of the txn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTxn(String value) {
        this.txn = value;
    }

}
