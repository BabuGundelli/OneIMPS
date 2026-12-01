
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for complaintType complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="complaintType"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;sequence&amp;gt;
 *         &amp;lt;element name="Creds" type="{http://npci.org/upi/schema/}credsType" minOccurs="0"/&amp;gt;
 *       &amp;lt;/sequence&amp;gt;
 *       &amp;lt;attribute name="reqAdjFlag" type="{http://npci.org/upi/schema/}adjFlagType" /&amp;gt;
 *       &amp;lt;attribute name="reqAdjCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="reqAdjAmount" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="orgSettRespCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="currCycle" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "complaintType", propOrder = {
    "creds"
})
public class ComplaintType {

    @XmlElement(name = "Creds")
    protected CredsType creds;
    @XmlAttribute(name = "reqAdjFlag")
    protected AdjFlagType reqAdjFlag;
    @XmlAttribute(name = "reqAdjCode")
    protected String reqAdjCode;
    @XmlAttribute(name = "reqAdjAmount")
    protected String reqAdjAmount;
    @XmlAttribute(name = "orgSettRespCode")
    protected String orgSettRespCode;
    @XmlAttribute(name = "currCycle")
    protected String currCycle;

    /**
     * Gets the value of the creds property.
     * 
     * @return
     *     possible object is
     *     {@link CredsType }
     *     
     */
    public CredsType getCreds() {
        return creds;
    }

    /**
     * Sets the value of the creds property.
     * 
     * @param value
     *     allowed object is
     *     {@link CredsType }
     *     
     */
    public void setCreds(CredsType value) {
        this.creds = value;
    }

    /**
     * Gets the value of the reqAdjFlag property.
     * 
     * @return
     *     possible object is
     *     {@link AdjFlagType }
     *     
     */
    public AdjFlagType getReqAdjFlag() {
        return reqAdjFlag;
    }

    /**
     * Sets the value of the reqAdjFlag property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdjFlagType }
     *     
     */
    public void setReqAdjFlag(AdjFlagType value) {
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
     * Gets the value of the orgSettRespCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrgSettRespCode() {
        return orgSettRespCode;
    }

    /**
     * Sets the value of the orgSettRespCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrgSettRespCode(String value) {
        this.orgSettRespCode = value;
    }

    /**
     * Gets the value of the currCycle property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrCycle() {
        return currCycle;
    }

    /**
     * Sets the value of the currCycle property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrCycle(String value) {
        this.currCycle = value;
    }

}
