
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for txnSubType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="txnSubType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAY"/&amp;gt;
 *     &amp;lt;enumeration value="COLLECT"/&amp;gt;
 *     &amp;lt;enumeration value="DEBIT"/&amp;gt;
 *     &amp;lt;enumeration value="CREDIT"/&amp;gt;
 *     &amp;lt;enumeration value="REFUND"/&amp;gt;
 *     &amp;lt;enumeration value="REVERSAL"/&amp;gt;
 *     &amp;lt;enumeration value="MANDATE"/&amp;gt;
 *     &amp;lt;enumeration value="CREATE"/&amp;gt;
 *     &amp;lt;enumeration value="UPDATE"/&amp;gt;
 *     &amp;lt;enumeration value="REVOKE"/&amp;gt;
 *     &amp;lt;enumeration value="PAUSE"/&amp;gt;
 *     &amp;lt;enumeration value="UNPAUSE"/&amp;gt;
 *     &amp;lt;enumeration value="TXN"/&amp;gt;
 *     &amp;lt;enumeration value="DISPUTE"/&amp;gt;
 *     &amp;lt;enumeration value="TXNDISPUTE"/&amp;gt;
 *     &amp;lt;enumeration value="PAYER"/&amp;gt;
 *     &amp;lt;enumeration value="PAYEE"/&amp;gt;
 *     &amp;lt;enumeration value="REMITTER"/&amp;gt;
 *     &amp;lt;enumeration value="BENEFICIARY"/&amp;gt;
 *     &amp;lt;enumeration value="DISPUTEHIST"/&amp;gt;
 *     &amp;lt;enumeration value="BANK-UIDAI"/&amp;gt;
 *     &amp;lt;enumeration value="BANK"/&amp;gt;
 *     &amp;lt;enumeration value="UIDAI"/&amp;gt;
 *     &amp;lt;enumeration value="PANAADHAAR"/&amp;gt;
 *     &amp;lt;enumeration value="ADVICE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "txnSubType")
@XmlEnum
public enum TxnSubType {

    PAY("PAY"),
    COLLECT("COLLECT"),
    DEBIT("DEBIT"),
    CREDIT("CREDIT"),
    REFUND("REFUND"),
    REVERSAL("REVERSAL"),
    MANDATE("MANDATE"),
    CREATE("CREATE"),
    UPDATE("UPDATE"),
    REVOKE("REVOKE"),
    PAUSE("PAUSE"),
    UNPAUSE("UNPAUSE"),
    TXN("TXN"),
    DISPUTE("DISPUTE"),
    TXNDISPUTE("TXNDISPUTE"),
    PAYER("PAYER"),
    PAYEE("PAYEE"),
    REMITTER("REMITTER"),
    BENEFICIARY("BENEFICIARY"),
    DISPUTEHIST("DISPUTEHIST"),
    DR_REVERSAL("DR_REVERSAL"),
    @XmlEnumValue("BANK-UIDAI")
    BANK_UIDAI("BANK-UIDAI"),
    BANK("BANK"),
    UIDAI("UIDAI"),
    PANAADHAAR("PANAADHAAR"),
    ADVICE("ADVICE");
    private final String value;

    TxnSubType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static TxnSubType fromValue(String v) {
        for (TxnSubType c: TxnSubType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
