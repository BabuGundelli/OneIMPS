
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for CurrValType complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="CurrValType"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;attribute name="baseCurr" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="uniQuotesId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="valEndTs" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="fxRate" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="markup" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="contraAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="txnAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="valueDate" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CurrValType")
public class CurrValType {

    @XmlAttribute(name = "baseCurr")
    protected String baseCurr;
    @XmlAttribute(name = "uniQuotesId")
    protected String uniQuotesId;
    @XmlAttribute(name = "valEndTs")
    protected String valEndTs;
    @XmlAttribute(name = "fxRate")
    protected String fxRate;
    @XmlAttribute(name = "markup")
    protected String markup;
    @XmlAttribute(name = "contraAmt")
    protected String contraAmt;
    @XmlAttribute(name = "txnAmt")
    protected String txnAmt;
    @XmlAttribute(name = "valueDate")
    protected String valueDate;

    /**
     * Gets the value of the baseCurr property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBaseCurr() {
        return baseCurr;
    }

    /**
     * Sets the value of the baseCurr property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBaseCurr(String value) {
        this.baseCurr = value;
    }

    /**
     * Gets the value of the uniQuotesId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUniQuotesId() {
        return uniQuotesId;
    }

    /**
     * Sets the value of the uniQuotesId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUniQuotesId(String value) {
        this.uniQuotesId = value;
    }

    /**
     * Gets the value of the valEndTs property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValEndTs() {
        return valEndTs;
    }

    /**
     * Sets the value of the valEndTs property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValEndTs(String value) {
        this.valEndTs = value;
    }

    /**
     * Gets the value of the fxRate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFxRate() {
        return fxRate;
    }

    /**
     * Sets the value of the fxRate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFxRate(String value) {
        this.fxRate = value;
    }

    /**
     * Gets the value of the markup property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMarkup() {
        return markup;
    }

    /**
     * Sets the value of the markup property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMarkup(String value) {
        this.markup = value;
    }

    /**
     * Gets the value of the contraAmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContraAmt() {
        return contraAmt;
    }

    /**
     * Sets the value of the contraAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContraAmt(String value) {
        this.contraAmt = value;
    }

    /**
     * Gets the value of the txnAmt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTxnAmt() {
        return txnAmt;
    }

    /**
     * Sets the value of the txnAmt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTxnAmt(String value) {
        this.txnAmt = value;
    }

    /**
     * Gets the value of the valueDate property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValueDate() {
        return valueDate;
    }

    /**
     * Sets the value of the valueDate property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValueDate(String value) {
        this.valueDate = value;
    }

}
