
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for anonymous complex type.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * 
 * &lt;pre&gt;
 * &amp;lt;complexType&amp;gt;
 *   &amp;lt;complexContent&amp;gt;
 *     &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *       &amp;lt;sequence&amp;gt;
 *         &amp;lt;element name="Head" type="{http://npci.org/upi/schema/}headType"/&amp;gt;
 *         &amp;lt;element name="Txn" type="{http://npci.org/upi/schema/}payTrans"/&amp;gt;
 *         &amp;lt;element name="Remitter" type="{http://npci.org/upi/schema/}RemitterType"/&amp;gt;
 *         &amp;lt;element name="Beneficiary" type="{http://npci.org/upi/schema/}BeneficiaryType"/&amp;gt;
 *       &amp;lt;/sequence&amp;gt;
 *     &amp;lt;/restriction&amp;gt;
 *   &amp;lt;/complexContent&amp;gt;
 * &amp;lt;/complexType&amp;gt;
 * &lt;/pre&gt;
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "head",
    "txn",
    "remitter",
    "beneficiary"
})
@XmlRootElement(name = "ReqBeneDetails")
public class ReqBeneDetails {

    @XmlElement(name = "Head", required = true)
    protected HeadType head;
    @XmlElement(name = "Txn", required = true)
    protected PayTrans txn;
    @XmlElement(name = "Remitter", required = true)
    protected RemitterType remitter;
    @XmlElement(name = "Beneficiary", required = true)
    protected BeneficiaryType beneficiary;

    /**
     * Gets the value of the head property.
     * 
     * @return
     *     possible object is
     *     {@link HeadType }
     *     
     */
    public HeadType getHead() {
        return head;
    }

    /**
     * Sets the value of the head property.
     * 
     * @param value
     *     allowed object is
     *     {@link HeadType }
     *     
     */
    public void setHead(HeadType value) {
        this.head = value;
    }

    /**
     * Gets the value of the txn property.
     * 
     * @return
     *     possible object is
     *     {@link PayTrans }
     *     
     */
    public PayTrans getTxn() {
        return txn;
    }

    /**
     * Sets the value of the txn property.
     * 
     * @param value
     *     allowed object is
     *     {@link PayTrans }
     *     
     */
    public void setTxn(PayTrans value) {
        this.txn = value;
    }

    /**
     * Gets the value of the remitter property.
     * 
     * @return
     *     possible object is
     *     {@link RemitterType }
     *     
     */
    public RemitterType getRemitter() {
        return remitter;
    }

    /**
     * Sets the value of the remitter property.
     * 
     * @param value
     *     allowed object is
     *     {@link RemitterType }
     *     
     */
    public void setRemitter(RemitterType value) {
        this.remitter = value;
    }

    /**
     * Gets the value of the beneficiary property.
     * 
     * @return
     *     possible object is
     *     {@link BeneficiaryType }
     *     
     */
    public BeneficiaryType getBeneficiary() {
        return beneficiary;
    }

    /**
     * Sets the value of the beneficiary property.
     * 
     * @param value
     *     allowed object is
     *     {@link BeneficiaryType }
     *     
     */
    public void setBeneficiary(BeneficiaryType value) {
        this.beneficiary = value;
    }

}
