
package olivecrypto.imps.udir;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.XmlValue;


/**
 * &lt;p&gt;Java class for ratingType complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="ratingType"&amp;gt;
 *   &amp;lt;simpleContent&amp;gt;
 *     &amp;lt;extension base="&amp;lt;http://www.w3.org/2001/XMLSchema&amp;gt;string"&amp;gt;
 *       &amp;lt;attribute name="verifiedAddress" type="{http://npci.org/udir/schema/}whiteListedConstant" /&amp;gt;
 *     &amp;lt;/extension&amp;gt;
 *   &amp;lt;/simpleContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ratingType", propOrder = {
    "value"
})
public class RatingType {

    @XmlValue
    protected String value;
    @XmlAttribute(name = "verifiedAddress")
    protected WhiteListedConstant verifiedAddress;

    /**
     * Gets the value of the value property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValue() {
        return value;
    }

    /**
     * Sets the value of the value property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValue(String value) {
        this.value = value;
    }

    /**
     * Gets the value of the verifiedAddress property.
     * 
     * @return
     *     possible object is
     *     {@link WhiteListedConstant }
     *     
     */
    public WhiteListedConstant getVerifiedAddress() {
        return verifiedAddress;
    }

    /**
     * Sets the value of the verifiedAddress property.
     * 
     * @param value
     *     allowed object is
     *     {@link WhiteListedConstant }
     *     
     */
    public void setVerifiedAddress(WhiteListedConstant value) {
        this.verifiedAddress = value;
    }

}
