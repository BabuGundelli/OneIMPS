
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for credType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="credType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR"/&amp;gt;
 *     &amp;lt;enumeration value="OTP"/&amp;gt;
 *     &amp;lt;enumeration value="PIN"/&amp;gt;
 *     &amp;lt;enumeration value="CARD"/&amp;gt;
 *     &amp;lt;enumeration value="PreApproved"/&amp;gt;
 *     &amp;lt;enumeration value="Challenge"/&amp;gt;
 *     &amp;lt;enumeration value="UPI-Mandate"/&amp;gt;
 *     &amp;lt;enumeration value="PostCredit"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "credType")
@XmlEnum
public enum CredType {

    AADHAAR("AADHAAR"),
    OTP("OTP"),
    PIN("PIN"),
    CARD("CARD"),
    @XmlEnumValue("PreApproved")
    PRE_APPROVED("PreApproved"),
    @XmlEnumValue("Challenge")
    CHALLENGE("Challenge"),
    @XmlEnumValue("UPI-Mandate")
    UPI_MANDATE("UPI-Mandate"),
    @XmlEnumValue("PostCredit")
    POST_CREDIT("PostCredit");
    private final String value;

    CredType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CredType fromValue(String v) {
        for (CredType c: CredType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
