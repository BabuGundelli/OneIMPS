
package olivecrypto.imps.udir;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for Complaint complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="Complaint"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;attribute name="reqAdjFlag" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="reqAdjCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="reqAdjAmount" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="comments" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Complaint")
public class Complaint {

    @XmlAttribute(name = "reqAdjFlag")
    protected String reqAdjFlag;
    @XmlAttribute(name = "reqAdjCode")
    protected String reqAdjCode;
    @XmlAttribute(name = "reqAdjAmount")
    protected String reqAdjAmount;
    @XmlAttribute(name = "comments")
    protected String comments;

    /**
     * Gets the value of the reqAdjFlag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReqAdjFlag() {
        return reqAdjFlag;
    }

    /**
     * Sets the value of the reqAdjFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReqAdjFlag(String value) {
        this.reqAdjFlag = value;
    }

    /**
     * Gets the value of the reqAdjCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReqAdjCode() {
        return reqAdjCode;
    }

    /**
     * Sets the value of the reqAdjCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReqAdjCode(String value) {
        this.reqAdjCode = value;
    }

    /**
     * Gets the value of the reqAdjAmount property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReqAdjAmount() {
        return reqAdjAmount;
    }

    /**
     * Sets the value of the reqAdjAmount property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReqAdjAmount(String value) {
        this.reqAdjAmount = value;
    }

    /**
     * Gets the value of the comments property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComments() {
        return comments;
    }

    /**
     * Sets the value of the comments property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComments(String value) {
        this.comments = value;
    }

}
