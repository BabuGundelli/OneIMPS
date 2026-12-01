
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for kycInfo complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="kycInfo"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;sequence&amp;gt;
 *         &amp;lt;element name="KYCData" type="{http://www.w3.org/2001/XMLSchema}anyType"/&amp;gt;
 *       &amp;lt;/sequence&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "kycInfo", propOrder = {
    "kycData"
})
public class KycInfo {

    @XmlElement(name = "KYCData", required = true)
    protected Object kycData;

    /**
     * Gets the value of the kycData property.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getKYCData() {
        return kycData;
    }

    /**
     * Sets the value of the kycData property.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setKYCData(Object value) {
        this.kycData = value;
    }

}
