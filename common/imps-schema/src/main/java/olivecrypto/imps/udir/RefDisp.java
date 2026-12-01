
package olivecrypto.imps.udir;

import java.math.BigDecimal;
import java.math.BigInteger;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for RefDisp complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="RefDisp"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;attribute name="adjAmt" type="{http://www.w3.org/2001/XMLSchema}decimal" /&amp;gt;
 *       &amp;lt;attribute name="adjCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="adjFlag" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="adjRefId" type="{http://www.w3.org/2001/XMLSchema}unsignedLong" /&amp;gt;
 *       &amp;lt;attribute name="adjTs" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="setCurrency" type="{http://www.w3.org/2001/XMLSchema}unsignedShort" /&amp;gt;
 *       &amp;lt;attribute name="type" use="required" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RefDisp")
public class RefDisp {

    @XmlAttribute(name = "adjAmt")
    protected BigDecimal adjAmt;
    @XmlAttribute(name = "adjCode")
    protected String adjCode;
    @XmlAttribute(name = "adjFlag")
    protected String adjFlag;
    @XmlAttribute(name = "adjRefId")
    @XmlSchemaType(name = "unsignedLong")
    protected BigInteger adjRefId;
    @XmlAttribute(name = "adjTs")
    protected String adjTs;
    @XmlAttribute(name = "setCurrency")
    @XmlSchemaType(name = "unsignedShort")
    protected Integer setCurrency;
    @XmlAttribute(name = "type", required = true)
    protected String type;

    /**
     * Gets the value of the adjAmt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAdjAmt() {
        return adjAmt;
    }

    /**
     * Sets the value of the adjAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAdjAmt(BigDecimal value) {
        this.adjAmt = value;
    }

    /**
     * Gets the value of the adjCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdjCode() {
        return adjCode;
    }

    /**
     * Sets the value of the adjCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdjCode(String value) {
        this.adjCode = value;
    }

    /**
     * Gets the value of the adjFlag property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdjFlag() {
        return adjFlag;
    }

    /**
     * Sets the value of the adjFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdjFlag(String value) {
        this.adjFlag = value;
    }

    /**
     * Gets the value of the adjRefId property.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getAdjRefId() {
        return adjRefId;
    }

    /**
     * Sets the value of the adjRefId property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setAdjRefId(BigInteger value) {
        this.adjRefId = value;
    }

    /**
     * Gets the value of the adjTs property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAdjTs() {
        return adjTs;
    }

    /**
     * Sets the value of the adjTs property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAdjTs(String value) {
        this.adjTs = value;
    }

    /**
     * Gets the value of the setCurrency property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getSetCurrency() {
        return setCurrency;
    }

    /**
     * Sets the value of the setCurrency property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setSetCurrency(Integer value) {
        this.setCurrency = value;
    }

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setType(String value) {
        this.type = value;
    }

}
