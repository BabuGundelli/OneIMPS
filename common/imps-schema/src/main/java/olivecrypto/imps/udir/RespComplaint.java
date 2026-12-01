
package olivecrypto.imps.udir;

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
 *         &amp;lt;element name="Head" type="{http://npci.org/udir/schema/}headType"/&amp;gt;
 *         &amp;lt;element name="Txn" type="{http://npci.org/udir/schema/}Txn"/&amp;gt;
 *         &amp;lt;element name="Complaint" type="{http://npci.org/udir/schema/}Complaint"/&amp;gt;
 *         &amp;lt;element name="Resp"&amp;gt;
 *           &amp;lt;complexType&amp;gt;
 *             &amp;lt;complexContent&amp;gt;
 *               &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *                 &amp;lt;sequence&amp;gt;
 *                   &amp;lt;element name="Ref" maxOccurs="unbounded" minOccurs="0"&amp;gt;
 *                     &amp;lt;complexType&amp;gt;
 *                       &amp;lt;complexContent&amp;gt;
 *                         &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *                           &amp;lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="settAmount" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="settCurrency" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="approvalNum" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="ifscCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="accountNumber" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="mmid" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="mobileNumber" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="orgRrn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="orgTxnDate" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="orgTxnAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="note" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="acquirerId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                         &amp;lt;/restriction&amp;gt;
 *                       &amp;lt;/complexContent&amp;gt;
 *                     &amp;lt;/complexType&amp;gt;
 *                   &amp;lt;/element&amp;gt;
 *                   &amp;lt;element name="RefDisp" maxOccurs="unbounded" minOccurs="0"&amp;gt;
 *                     &amp;lt;complexType&amp;gt;
 *                       &amp;lt;complexContent&amp;gt;
 *                         &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
 *                           &amp;lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="adjAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="settCurrency" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="adjTs" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="adjRefId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="adjCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                           &amp;lt;attribute name="adjFlag" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                         &amp;lt;/restriction&amp;gt;
 *                       &amp;lt;/complexContent&amp;gt;
 *                     &amp;lt;/complexType&amp;gt;
 *                   &amp;lt;/element&amp;gt;
 *                 &amp;lt;/sequence&amp;gt;
 *                 &amp;lt;attribute name="reqMsgId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="crn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="result" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
 *                 &amp;lt;attribute name="txnRespCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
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
    "complaint",
    "resp"
})
@XmlRootElement(name = "RespComplaint")
public class RespComplaint {

    @XmlElement(name = "Head", required = true)
    protected HeadType head;
    @XmlElement(name = "Txn", required = true)
    protected Txn txn;
    @XmlElement(name = "Complaint", required = true)
    protected Complaint complaint;
    @XmlElement(name = "Resp", required = true)
    protected RespComplaint.Resp resp;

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
     *     {@link Txn }
     *     
     */
    public Txn getTxn() {
        return txn;
    }

    /**
     * Sets the value of the txn property.
     * 
     * @param value
     *     allowed object is
     *     {@link Txn }
     *     
     */
    public void setTxn(Txn value) {
        this.txn = value;
    }

    /**
     * Gets the value of the complaint property.
     * 
     * @return
     *     possible object is
     *     {@link Complaint }
     *     
     */
    public Complaint getComplaint() {
        return complaint;
    }

    /**
     * Sets the value of the complaint property.
     * 
     * @param value
     *     allowed object is
     *     {@link Complaint }
     *     
     */
    public void setComplaint(Complaint value) {
        this.complaint = value;
    }

    /**
     * Gets the value of the resp property.
     * 
     * @return
     *     possible object is
     *     {@link RespComplaint.Resp }
     *     
     */
    public RespComplaint.Resp getResp() {
        return resp;
    }

    /**
     * Sets the value of the resp property.
     * 
     * @param value
     *     allowed object is
     *     {@link RespComplaint.Resp }
     *     
     */
    public void setResp(RespComplaint.Resp value) {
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
     *         &amp;lt;element name="Ref" maxOccurs="unbounded" minOccurs="0"&amp;gt;
     *           &amp;lt;complexType&amp;gt;
     *             &amp;lt;complexContent&amp;gt;
     *               &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
     *                 &amp;lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="settAmount" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="settCurrency" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="approvalNum" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="ifscCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="accountNumber" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="mmid" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="mobileNumber" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="orgRrn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="orgTxnDate" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="orgTxnAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="note" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="acquirerId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *               &amp;lt;/restriction&amp;gt;
     *             &amp;lt;/complexContent&amp;gt;
     *           &amp;lt;/complexType&amp;gt;
     *         &amp;lt;/element&amp;gt;
     *         &amp;lt;element name="RefDisp" maxOccurs="unbounded" minOccurs="0"&amp;gt;
     *           &amp;lt;complexType&amp;gt;
     *             &amp;lt;complexContent&amp;gt;
     *               &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&amp;gt;
     *                 &amp;lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="adjAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="settCurrency" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="adjTs" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="adjRefId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="adjCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *                 &amp;lt;attribute name="adjFlag" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *               &amp;lt;/restriction&amp;gt;
     *             &amp;lt;/complexContent&amp;gt;
     *           &amp;lt;/complexType&amp;gt;
     *         &amp;lt;/element&amp;gt;
     *       &amp;lt;/sequence&amp;gt;
     *       &amp;lt;attribute name="reqMsgId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="crn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="result" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
     *       &amp;lt;attribute name="txnRespCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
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
        "refDisp"
    })
    public static class Resp {

        @XmlElement(name = "Ref")
        protected List<RespComplaint.Resp.Ref> ref;
        @XmlElement(name = "RefDisp")
        protected List<RespComplaint.Resp.RefDisp> refDisp;
        @XmlAttribute(name = "reqMsgId")
        protected String reqMsgId;
        @XmlAttribute(name = "crn")
        protected String crn;
        @XmlAttribute(name = "result")
        protected String result;
        @XmlAttribute(name = "txnRespCode")
        protected String txnRespCode;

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
         * {@link RespComplaint.Resp.Ref }
         * 
         * 
         */
        public List<RespComplaint.Resp.Ref> getRef() {
            if (ref == null) {
                ref = new ArrayList<RespComplaint.Resp.Ref>();
            }
            return this.ref;
        }

        /**
         * Gets the value of the refDisp property.
         * 
         * &lt;p&gt;
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a &lt;CODE&gt;set&lt;/CODE&gt; method for the refDisp property.
         * 
         * &lt;p&gt;
         * For example, to add a new item, do as follows:
         * &lt;pre&gt;
         *    getRefDisp().add(newItem);
         * &lt;/pre&gt;
         * 
         * 
         * &lt;p&gt;
         * Objects of the following type(s) are allowed in the list
         * {@link RespComplaint.Resp.RefDisp }
         * 
         * 
         */
        public List<RespComplaint.Resp.RefDisp> getRefDisp() {
            if (refDisp == null) {
                refDisp = new ArrayList<RespComplaint.Resp.RefDisp>();
            }
            return this.refDisp;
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
         * Gets the value of the crn property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCrn() {
            return crn;
        }

        /**
         * Sets the value of the crn property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCrn(String value) {
            this.crn = value;
        }

        /**
         * Gets the value of the result property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getResult() {
            return result;
        }

        /**
         * Sets the value of the result property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setResult(String value) {
            this.result = value;
        }

        /**
         * Gets the value of the txnRespCode property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTxnRespCode() {
            return txnRespCode;
        }

        /**
         * Sets the value of the txnRespCode property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTxnRespCode(String value) {
            this.txnRespCode = value;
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
         *       &amp;lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="settAmount" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="settCurrency" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="approvalNum" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="code" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="ifscCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="accountNumber" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="mmid" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="mobileNumber" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="orgRrn" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="orgTxnDate" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="orgTxnAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="note" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="acquirerId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *     &amp;lt;/restriction&amp;gt;
         *   &amp;lt;/complexContent&amp;gt;
         * &amp;lt;/complexType&amp;gt;
         * &lt;/pre&gt;
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class Ref {

            @XmlAttribute(name = "type")
            protected String type;
            @XmlAttribute(name = "settAmount")
            protected String settAmount;
            @XmlAttribute(name = "settCurrency")
            protected String settCurrency;
            @XmlAttribute(name = "approvalNum")
            protected String approvalNum;
            @XmlAttribute(name = "code")
            protected String code;
            @XmlAttribute(name = "ifscCode")
            protected String ifscCode;
            @XmlAttribute(name = "accountNumber")
            protected String accountNumber;
            @XmlAttribute(name = "mmid")
            protected String mmid;
            @XmlAttribute(name = "mobileNumber")
            protected String mobileNumber;
            @XmlAttribute(name = "orgRrn")
            protected String orgRrn;
            @XmlAttribute(name = "orgTxnDate")
            protected String orgTxnDate;
            @XmlAttribute(name = "orgTxnAmt")
            protected String orgTxnAmt;
            @XmlAttribute(name = "note")
            protected String note;
            @XmlAttribute(name = "acquirerId")
            protected String acquirerId;
            @XmlAttribute(name = "adjRemarks")
            protected String adjRemarks;
            @XmlAttribute(name = "procStatus")
            protected String procStatus;
            @XmlAttribute(name = "adjFlag")
            protected String adjFlag;
            @XmlAttribute(name = "adjCode")
            protected String adjCode;
            @XmlAttribute(name = "adjAmt")
            protected String adjAmt;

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

            /**
             * Gets the value of the settAmount property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSettAmount() {
                return settAmount;
            }

            /**
             * Sets the value of the settAmount property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSettAmount(String value) {
                this.settAmount = value;
            }

            /**
             * Gets the value of the settCurrency property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSettCurrency() {
                return settCurrency;
            }

            /**
             * Sets the value of the settCurrency property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSettCurrency(String value) {
                this.settCurrency = value;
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
             * Gets the value of the code property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCode() {
                return code;
            }

            /**
             * Sets the value of the code property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCode(String value) {
                this.code = value;
            }

            /**
             * Gets the value of the ifscCode property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getIfscCode() {
                return ifscCode;
            }

            /**
             * Sets the value of the ifscCode property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setIfscCode(String value) {
                this.ifscCode = value;
            }

            /**
             * Gets the value of the accountNumber property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAccountNumber() {
                return accountNumber;
            }

            /**
             * Sets the value of the accountNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAccountNumber(String value) {
                this.accountNumber = value;
            }

            /**
             * Gets the value of the mmid property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMmid() {
                return mmid;
            }

            /**
             * Sets the value of the mmid property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMmid(String value) {
                this.mmid = value;
            }

            /**
             * Gets the value of the mobileNumber property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMobileNumber() {
                return mobileNumber;
            }

            /**
             * Sets the value of the mobileNumber property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMobileNumber(String value) {
                this.mobileNumber = value;
            }

            /**
             * Gets the value of the orgRrn property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOrgRrn() {
                return orgRrn;
            }

            /**
             * Sets the value of the orgRrn property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOrgRrn(String value) {
                this.orgRrn = value;
            }

            /**
             * Gets the value of the orgTxnDate property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOrgTxnDate() {
                return orgTxnDate;
            }

            /**
             * Sets the value of the orgTxnDate property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOrgTxnDate(String value) {
                this.orgTxnDate = value;
            }

            /**
             * Gets the value of the orgTxnAmt property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getOrgTxnAmt() {
                return orgTxnAmt;
            }

            /**
             * Sets the value of the orgTxnAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setOrgTxnAmt(String value) {
                this.orgTxnAmt = value;
            }

            /**
             * Gets the value of the note property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNote() {
                return note;
            }

            /**
             * Sets the value of the note property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNote(String value) {
                this.note = value;
            }

            /**
             * Gets the value of the acquirerId property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAcquirerId() {
                return acquirerId;
            }

            /**
             * Sets the value of the acquirerId property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAcquirerId(String value) {
                this.acquirerId = value;
            }
            /**
             * Gets the value of the procStatus property.
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getProcStatus() {
                return procStatus;
            }

            /**
             * Sets the value of the procStatus property.
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setProcStatus(String value) {
                this.procStatus = value;
            }

            /**
             * Gets the value of the adjRemarks property.
             *
             * @return
             *     possible object is
             *     {@link String }
             *
             */
            public String getAdjRemarks() {
                return adjRemarks;
            }

            /**
             * Sets the value of the adjRemarks property.
             *
             * @param value
             *     allowed object is
             *     {@link String }
             *
             */
            public void setAdjRemarks(String value) {
                this.adjRemarks = value;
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
			 * Gets the value of the adjAmt property.
			 *
			 * @return possible object is {@link String }
			 *
			 */
            public String getAdjAmt() {
                return adjAmt;
            }
            /**
			 * Sets the value of the adjAmt property.
			 *
			 * @param value allowed object is {@link String }
			 *
			 */
            public void setAdjAmt(String value) {
                this.adjAmt = value;
            
            }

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
         *       &amp;lt;attribute name="type" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="adjAmt" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="settCurrency" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="adjTs" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="adjRefId" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="adjCode" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *       &amp;lt;attribute name="adjFlag" type="{http://www.w3.org/2001/XMLSchema}string" /&amp;gt;
         *     &amp;lt;/restriction&amp;gt;
         *   &amp;lt;/complexContent&amp;gt;
         * &amp;lt;/complexType&amp;gt;
         * &lt;/pre&gt;
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "")
        public static class RefDisp {

            @XmlAttribute(name = "type")
            protected String type;
            @XmlAttribute(name = "adjAmt")
            protected String adjAmt;
            @XmlAttribute(name = "settCurrency")
            protected String settCurrency;
            @XmlAttribute(name = "adjTs")
            protected String adjTs;
            @XmlAttribute(name = "adjRefId")
            protected String adjRefId;
            @XmlAttribute(name = "adjCode")
            protected String adjCode;
            @XmlAttribute(name = "adjFlag")
            protected String adjFlag;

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

            /**
             * Gets the value of the adjAmt property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAdjAmt() {
                return adjAmt;
            }

            /**
             * Sets the value of the adjAmt property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAdjAmt(String value) {
                this.adjAmt = value;
            }

            /**
             * Gets the value of the settCurrency property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSettCurrency() {
                return settCurrency;
            }

            /**
             * Sets the value of the settCurrency property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSettCurrency(String value) {
                this.settCurrency = value;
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
             * Gets the value of the adjRefId property.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAdjRefId() {
                return adjRefId;
            }

            /**
             * Sets the value of the adjRefId property.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAdjRefId(String value) {
                this.adjRefId = value;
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

        }

    }

}
