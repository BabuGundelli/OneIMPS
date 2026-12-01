
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for txnType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="txnType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="CWD"/&amp;gt;
 *     &amp;lt;enumeration value="CD"/&amp;gt;
 *     &amp;lt;enumeration value="RTGS"/&amp;gt;
 *     &amp;lt;enumeration value="NEFT"/&amp;gt;
 *     &amp;lt;enumeration value="UPI"/&amp;gt;
 *     &amp;lt;enumeration value="IMPS"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "txnType")
@XmlEnum
public enum TxnType {

    CWD,
    CD,
    RTGS,
    NEFT,
    UPI,
    IMPS;

    public String value() {
        return name();
    }

    public static TxnType fromValue(String v) {
        return valueOf(v);
    }

}
