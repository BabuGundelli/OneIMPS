
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for institutionType complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType name="institutionType"&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;sequence&amp;gt;
 *         &amp;lt;element name="Name" type="{http://npci.org/upi/schema/}institutionName"/&amp;gt;
 *         &amp;lt;element name="Purpose" type="{http://npci.org/upi/schema/}institutionPurpose"/&amp;gt;
 *         &amp;lt;element name="Originator" type="{http://npci.org/upi/schema/}institutionOriginator"/&amp;gt;
 *         &amp;lt;element name="Beneficiary" type="{http://npci.org/upi/schema/}institutionBeneficiary"/&amp;gt;
 *         &amp;lt;element name="CurrVal" type="{http://npci.org/upi/schema/}CurrValType"/&amp;gt;
 *       &amp;lt;/sequence&amp;gt;
 *       &amp;lt;attribute name="type" use="required" type="{http://npci.org/upi/schema/}institutionAttrType" /&amp;gt;
 *       &amp;lt;attribute name="route" use="required" type="{http://npci.org/upi/schema/}institutionRoute" /&amp;gt;
 *       &amp;lt;attribute name="netInstId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="QrPayLoad" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="conCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="baseCurr" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *       &amp;lt;attribute name="tenor" type="{http://npci.org/upi/schema/}tenorConstants" /&amp;gt;
 *       &amp;lt;attribute name="validity" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "institutionType", propOrder = {
    "name",
    "purpose",
    "originator",
    "beneficiary",
    "currVal"
})
public class InstitutionType {

    @XmlElement(name = "Name", required = true)
    protected InstitutionName name;
    @XmlElement(name = "Purpose", required = true)
    protected InstitutionPurpose purpose;
    @XmlElement(name = "Originator", required = true)
    protected InstitutionOriginator originator;
    @XmlElement(name = "Beneficiary", required = true)
    protected InstitutionBeneficiary beneficiary;
    @XmlElement(name = "CurrVal", required = true)
    protected CurrValType currVal;
    @XmlAttribute(name = "type", required = true)
    protected InstitutionAttrType type;
    @XmlAttribute(name = "route", required = true)
    protected InstitutionRoute route;
    @XmlAttribute(name = "netInstId")
    protected String netInstId;
    @XmlAttribute(name = "QrPayLoad")
    protected String qrPayLoad;
    @XmlAttribute(name = "conCode")
    protected String conCode;
    @XmlAttribute(name = "baseCurr")
    protected String baseCurr;
    @XmlAttribute(name = "tenor")
    protected TenorConstants tenor;
    @XmlAttribute(name = "validity")
    protected String validity;

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link InstitutionName }
     *     
     */
    public InstitutionName getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstitutionName }
     *     
     */
    public void setName(InstitutionName value) {
        this.name = value;
    }

    /**
     * Gets the value of the purpose property.
     * 
     * @return
     *     possible object is
     *     {@link InstitutionPurpose }
     *     
     */
    public InstitutionPurpose getPurpose() {
        return purpose;
    }

    /**
     * Sets the value of the purpose property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstitutionPurpose }
     *     
     */
    public void setPurpose(InstitutionPurpose value) {
        this.purpose = value;
    }

    /**
     * Gets the value of the originator property.
     * 
     * @return
     *     possible object is
     *     {@link InstitutionOriginator }
     *     
     */
    public InstitutionOriginator getOriginator() {
        return originator;
    }

    /**
     * Sets the value of the originator property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstitutionOriginator }
     *     
     */
    public void setOriginator(InstitutionOriginator value) {
        this.originator = value;
    }

    /**
     * Gets the value of the beneficiary property.
     * 
     * @return
     *     possible object is
     *     {@link InstitutionBeneficiary }
     *     
     */
    public InstitutionBeneficiary getBeneficiary() {
        return beneficiary;
    }

    /**
     * Sets the value of the beneficiary property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstitutionBeneficiary }
     *     
     */
    public void setBeneficiary(InstitutionBeneficiary value) {
        this.beneficiary = value;
    }

    /**
     * Gets the value of the currVal property.
     * 
     * @return
     *     possible object is
     *     {@link CurrValType }
     *     
     */
    public CurrValType getCurrVal() {
        return currVal;
    }

    /**
     * Sets the value of the currVal property.
     * 
     * @param value
     *     allowed object is
     *     {@link CurrValType }
     *     
     */
    public void setCurrVal(CurrValType value) {
        this.currVal = value;
    }

    /**
     * Gets the value of the type property.
     * 
     * @return
     *     possible object is
     *     {@link InstitutionAttrType }
     *     
     */
    public InstitutionAttrType getType() {
        return type;
    }

    /**
     * Sets the value of the type property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstitutionAttrType }
     *     
     */
    public void setType(InstitutionAttrType value) {
        this.type = value;
    }

    /**
     * Gets the value of the route property.
     * 
     * @return
     *     possible object is
     *     {@link InstitutionRoute }
     *     
     */
    public InstitutionRoute getRoute() {
        return route;
    }

    /**
     * Sets the value of the route property.
     * 
     * @param value
     *     allowed object is
     *     {@link InstitutionRoute }
     *     
     */
    public void setRoute(InstitutionRoute value) {
        this.route = value;
    }

    /**
     * Gets the value of the netInstId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNetInstId() {
        return netInstId;
    }

    /**
     * Sets the value of the netInstId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNetInstId(String value) {
        this.netInstId = value;
    }

    /**
     * Gets the value of the qrPayLoad property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQrPayLoad() {
        return qrPayLoad;
    }

    /**
     * Sets the value of the qrPayLoad property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQrPayLoad(String value) {
        this.qrPayLoad = value;
    }

    /**
     * Gets the value of the conCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConCode() {
        return conCode;
    }

    /**
     * Sets the value of the conCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConCode(String value) {
        this.conCode = value;
    }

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
     * Gets the value of the tenor property.
     * 
     * @return
     *     possible object is
     *     {@link TenorConstants }
     *     
     */
    public TenorConstants getTenor() {
        return tenor;
    }

    /**
     * Sets the value of the tenor property.
     * 
     * @param value
     *     allowed object is
     *     {@link TenorConstants }
     *     
     */
    public void setTenor(TenorConstants value) {
        this.tenor = value;
    }

    /**
     * Gets the value of the validity property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getValidity() {
        return validity;
    }

    /**
     * Sets the value of the validity property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setValidity(String value) {
        this.validity = value;
    }

}
