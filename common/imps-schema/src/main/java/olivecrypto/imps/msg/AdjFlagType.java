
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for adjFlagType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="adjFlagType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="RRC"/&amp;gt;
 *     &amp;lt;enumeration value="RET"/&amp;gt;
 *     &amp;lt;enumeration value="PBRB"/&amp;gt;
 *     &amp;lt;enumeration value="TCC"/&amp;gt;
 *     &amp;lt;enumeration value="DRC"/&amp;gt;
 *     &amp;lt;enumeration value="NAC"/&amp;gt;
 *     &amp;lt;enumeration value="REF"/&amp;gt;
 *     &amp;lt;enumeration value="BTO"/&amp;gt;
 *     &amp;lt;enumeration value="PTO"/&amp;gt;
 *     &amp;lt;enumeration value="BUU"/&amp;gt;
 *     &amp;lt;enumeration value="PUU"/&amp;gt;
 *     &amp;lt;enumeration value="RUU"/&amp;gt;
 *     &amp;lt;enumeration value="PR2C"/&amp;gt;
 *     &amp;lt;enumeration value="UTO"/&amp;gt;
 *     &amp;lt;enumeration value="B"/&amp;gt;
 *     &amp;lt;enumeration value="A"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "adjFlagType")
@XmlEnum
public enum AdjFlagType {

    RRC("RRC"),
    RET("RET"),
    PBRB("PBRB"),
    TCC("TCC"),
    DRC("DRC"),
    NAC("NAC"),
    REF("REF"),
    BTO("BTO"),
    PTO("PTO"),
    BUU("BUU"),
    PUU("PUU"),
    RUU("RUU"),
    @XmlEnumValue("PR2C")
    PR_2_C("PR2C"),
    UTO("UTO"),
    B("B"),
    A("A"),
    @XmlEnumValue("")
    BLANK("");

    private final String value;

    AdjFlagType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static AdjFlagType fromValue(String v) {
        for (AdjFlagType c: AdjFlagType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
