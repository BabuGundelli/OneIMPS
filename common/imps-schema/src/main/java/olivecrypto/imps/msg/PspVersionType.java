
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for pspVersionType complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="pspVersionType"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;attribute name="no" type="{http://npci.org/upi/schema/}pspVersionNo" /&amp;gt;
 *       &amp;lt;attribute name="description" type="{http://npci.org/upi/schema/}pspVersionDesc" /&amp;gt;
 *       &amp;lt;attribute name="mandatory" type="{http://npci.org/upi/schema/}pspVersionMandatory" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "pspVersionType")
public class PspVersionType {

    @XmlAttribute(name = "no")
    protected String no;
    @XmlAttribute(name = "description")
    protected PspVersionDesc description;
    @XmlAttribute(name = "mandatory")
    protected PspVersionMandatory mandatory;

    /**
     * Gets the value of the no property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNo() {
        return no;
    }

    /**
     * Sets the value of the no property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNo(String value) {
        this.no = value;
    }

    /**
     * Gets the value of the description property.
     * 
     * @return
     *     possible object is
     *     {@link PspVersionDesc }
     *     
     */
    public PspVersionDesc getDescription() {
        return description;
    }

    /**
     * Sets the value of the description property.
     * 
     * @param value
     *     allowed object is
     *     {@link PspVersionDesc }
     *     
     */
    public void setDescription(PspVersionDesc value) {
        this.description = value;
    }

    /**
     * Gets the value of the mandatory property.
     * 
     * @return
     *     possible object is
     *     {@link PspVersionMandatory }
     *     
     */
    public PspVersionMandatory getMandatory() {
        return mandatory;
    }

    /**
     * Sets the value of the mandatory property.
     * 
     * @param value
     *     allowed object is
     *     {@link PspVersionMandatory }
     *     
     */
    public void setMandatory(PspVersionMandatory value) {
        this.mandatory = value;
    }

}
