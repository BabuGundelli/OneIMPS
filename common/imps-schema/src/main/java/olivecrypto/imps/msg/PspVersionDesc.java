
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for pspVersionDesc.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="pspVersionDesc"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="Basic UPI 1.0 version"/&amp;gt;
 *     &amp;lt;enumeration value="UPI 2.0 version: All tag level changes"/&amp;gt;
 *     &amp;lt;enumeration value="UPI 2.0 Mandate"/&amp;gt;
 *     &amp;lt;enumeration value="REFUND"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR"/&amp;gt;
 *     &amp;lt;enumeration value="VALCUST"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "pspVersionDesc")
@XmlEnum
public enum PspVersionDesc {

    @XmlEnumValue("Basic UPI 1.0 version")
    BASIC_UPI_1_0_VERSION("Basic UPI 1.0 version"),
    @XmlEnumValue("UPI 2.0 version: All tag level changes")
    UPI_2_0_VERSION_ALL_TAG_LEVEL_CHANGES("UPI 2.0 version: All tag level changes"),
    @XmlEnumValue("UPI 2.0 Mandate")
    UPI_2_0_MANDATE("UPI 2.0 Mandate"),
    REFUND("REFUND"),
    AADHAAR("AADHAAR"),
    VALCUST("VALCUST");
    private final String value;

    PspVersionDesc(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PspVersionDesc fromValue(String v) {
        for (PspVersionDesc c: PspVersionDesc.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
