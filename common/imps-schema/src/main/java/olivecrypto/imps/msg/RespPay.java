
package olivecrypto.imps.msg;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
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
 *         &amp;lt;element name="Resp"&amp;gt;
 *           &amp;lt;complexType&amp;gt;
 *             &amp;lt;complexContent&amp;gt;
 *               &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *                 &amp;lt;sequence&amp;gt;
 *                   &amp;lt;element name="Ref" type="{http://npci.org/upi/schema/}ref" maxOccurs="50" minOccurs="0"/&amp;gt;
 *                   &amp;lt;element name="Consent" type="{http://npci.org/upi/schema/}consentType" minOccurs="0"/&amp;gt;
 *                 &amp;lt;/sequence&amp;gt;
 *                 &amp;lt;attribute name="approvalNum" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="reqMsgId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="result" type="{http://npci.org/upi/schema/}resultType" /&amp;gt;
 *                 &amp;lt;attribute name="errCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="actn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="authCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="uidaiError" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *               &amp;lt;/restriction&amp;gt;
 *             &amp;lt;/complexContent&amp;gt;
 *           &amp;lt;/complexType&amp;gt;
 *         &amp;lt;/element&amp;gt;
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
    "resp"
})
@XmlRootElement(name = "RespPay")
public class RespPay {

    @XmlElement(name = "Head", required = true)
    protected HeadType head;
    @XmlElement(name = "Txn", required = true)
    protected PayTrans txn;
    @XmlElement(name = "Resp", required = true)
    protected RespPay.Resp resp;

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
     * Gets the value of the resp property.
     * 
     * @return
     *     possible object is
     *     {@link RespPay.Resp }
     *     
     */
    public RespPay.Resp getResp() {
        return resp;
    }

    /**
     * Sets the value of the resp property.
     * 
     * @param value
     *     allowed object is
     *     {@link RespPay.Resp }
     *     
     */
    public void setResp(RespPay.Resp value) {
        this.resp = value;
    }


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
     *         &amp;lt;element name="Ref" type="{http://npci.org/upi/schema/}ref" maxOccurs="50" minOccurs="0"/&amp;gt;
     *         &amp;lt;element name="Consent" type="{http://npci.org/upi/schema/}consentType" minOccurs="0"/&amp;gt;
     *       &amp;lt;/sequence&amp;gt;
     *       &amp;lt;attribute name="approvalNum" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="reqMsgId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="result" type="{http://npci.org/upi/schema/}resultType" /&amp;gt;
     *       &amp;lt;attribute name="errCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="actn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="authCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="uidaiError" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *     &amp;lt;/restriction&amp;gt;
     *   &amp;lt;/complexContent&amp;gt;
     * &amp;lt;/complexType&amp;gt;
     * &lt;/pre&gt;
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "ref",
        "consent"
    })
    public static class Resp {

        @XmlElement(name = "Ref")
        protected List<Ref> ref;
        @XmlElement(name = "Consent")
        protected ConsentType consent;
        @XmlAttribute(name = "approvalNum")
        protected String approvalNum;
        @XmlAttribute(name = "reqMsgId")
        protected String reqMsgId;
        @XmlAttribute(name = "result")
        protected ResultType result;
        @XmlAttribute(name = "errCode")
        protected String errCode;
        @XmlAttribute(name = "actn")
        protected String actn;
        @XmlAttribute(name = "authCode")
        protected String authCode;
        @XmlAttribute(name = "uidaiError")
        protected String uidaiError;
        // Added for Bulk Payments (NPCI Bulk Payments TSD 4.2.2) - consolidated counts/amounts
        // across all credit instructions in the bulk transaction. Optional/unused by existing
        // single-payee callers.
        @XmlAttribute(name = "totalCount")
        protected String totalCount;
        @XmlAttribute(name = "successCount")
        protected String successCount;
        @XmlAttribute(name = "failureCount")
        protected String failureCount;
        @XmlAttribute(name = "deemedCount")
        protected String deemedCount;
        @XmlAttribute(name = "totalAmount")
        protected String totalAmount;
        @XmlAttribute(name = "successAmount")
        protected String successAmount;
        @XmlAttribute(name = "failureAmount")
        protected String failureAmount;
        @XmlAttribute(name = "deemedAmount")
        protected String deemedAmount;

        /**
         * Gets the value of the totalCount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getTotalCount() {
            return totalCount;
        }

        /**
         * Sets the value of the totalCount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setTotalCount(String value) {
            this.totalCount = value;
        }

        /**
         * Gets the value of the successCount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getSuccessCount() {
            return successCount;
        }

        /**
         * Sets the value of the successCount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setSuccessCount(String value) {
            this.successCount = value;
        }

        /**
         * Gets the value of the failureCount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getFailureCount() {
            return failureCount;
        }

        /**
         * Sets the value of the failureCount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setFailureCount(String value) {
            this.failureCount = value;
        }

        /**
         * Gets the value of the deemedCount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getDeemedCount() {
            return deemedCount;
        }

        /**
         * Sets the value of the deemedCount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setDeemedCount(String value) {
            this.deemedCount = value;
        }

        /**
         * Gets the value of the totalAmount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getTotalAmount() {
            return totalAmount;
        }

        /**
         * Sets the value of the totalAmount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setTotalAmount(String value) {
            this.totalAmount = value;
        }

        /**
         * Gets the value of the successAmount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getSuccessAmount() {
            return successAmount;
        }

        /**
         * Sets the value of the successAmount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setSuccessAmount(String value) {
            this.successAmount = value;
        }

        /**
         * Gets the value of the failureAmount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getFailureAmount() {
            return failureAmount;
        }

        /**
         * Sets the value of the failureAmount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setFailureAmount(String value) {
            this.failureAmount = value;
        }

        /**
         * Gets the value of the deemedAmount property (Bulk Payments only).
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getDeemedAmount() {
            return deemedAmount;
        }

        /**
         * Sets the value of the deemedAmount property (Bulk Payments only).
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setDeemedAmount(String value) {
            this.deemedAmount = value;
        }

        /**
         * Gets the value of the ref property.
         * 
         * &lt;p&gt;
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a &lt;CODE&gt;set&lt;/CODE&gt; method for the ref property.
         * 
         * &lt;p&gt;
         * For example, to add a new item, do as follows:
         * &lt;pre&gt;
         *    getRef().add(newItem);
         * &lt;/pre&gt;
         * 
         * 
         * &lt;p&gt;
         * Objects of the following type(s) are allowed in the list
         * {@link Ref }
         * 
         * 
         */
        public List<Ref> getRef() {
            if (ref == null) {
                ref = new ArrayList<Ref>();
            }
            return this.ref;
        }

        /**
         * Gets the value of the consent property.
         * 
         * @return
         *     possible object is
         *     {@link ConsentType }
         *     
         */
        public ConsentType getConsent() {
            return consent;
        }

        /**
         * Sets the value of the consent property.
         * 
         * @param value
         *     allowed object is
         *     {@link ConsentType }
         *     
         */
        public void setConsent(ConsentType value) {
            this.consent = value;
        }

        /**
         * Gets the value of the approvalNum property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getApprovalNum() {
            return approvalNum;
        }

        /**
         * Sets the value of the approvalNum property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setApprovalNum(String value) {
            this.approvalNum = value;
        }

        /**
         * Gets the value of the reqMsgId property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getReqMsgId() {
            return reqMsgId;
        }

        /**
         * Sets the value of the reqMsgId property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setReqMsgId(String value) {
            this.reqMsgId = value;
        }

        /**
         * Gets the value of the result property.
         * 
         * @return
         *     possible object is
         *     {@link ResultType }
         *     
         */
        public ResultType getResult() {
            return result;
        }

        /**
         * Sets the value of the result property.
         * 
         * @param value
         *     allowed object is
         *     {@link ResultType }
         *     
         */
        public void setResult(ResultType value) {
            this.result = value;
        }

        /**
         * Gets the value of the errCode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getErrCode() {
            return errCode;
        }

        /**
         * Sets the value of the errCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setErrCode(String value) {
            this.errCode = value;
        }

        /**
         * Gets the value of the actn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getActn() {
            return actn;
        }

        /**
         * Sets the value of the actn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setActn(String value) {
            this.actn = value;
        }

        /**
         * Gets the value of the authCode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAuthCode() {
            return authCode;
        }

        /**
         * Sets the value of the authCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAuthCode(String value) {
            this.authCode = value;
        }

        /**
         * Gets the value of the uidaiError property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUidaiError() {
            return uidaiError;
        }

        /**
         * Sets the value of the uidaiError property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUidaiError(String value) {
            this.uidaiError = value;
        }

    }

}
