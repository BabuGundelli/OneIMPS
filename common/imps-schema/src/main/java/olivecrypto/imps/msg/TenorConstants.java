
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for tenorConstants.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="tenorConstants"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="TODAY"/&amp;gt;
 *     &amp;lt;enumeration value="TOM"/&amp;gt;
 *     &amp;lt;enumeration value="SPOT"/&amp;gt;
 *     &amp;lt;enumeration value="D1"/&amp;gt;
 *     &amp;lt;enumeration value="W1"/&amp;gt;
 *     &amp;lt;enumeration value="M1"/&amp;gt;
 *     &amp;lt;enumeration value="M2"/&amp;gt;
 *     &amp;lt;enumeration value="M3"/&amp;gt;
 *     &amp;lt;enumeration value="M4"/&amp;gt;
 *     &amp;lt;enumeration value="M5"/&amp;gt;
 *     &amp;lt;enumeration value="M6"/&amp;gt;
 *     &amp;lt;enumeration value="M9"/&amp;gt;
 *     &amp;lt;enumeration value="Y1"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "tenorConstants")
@XmlEnum
public enum TenorConstants {

    TODAY("TODAY"),
    TOM("TOM"),
    SPOT("SPOT"),
    @XmlEnumValue("D1")
    D_1("D1"),
    @XmlEnumValue("W1")
    W_1("W1"),
    @XmlEnumValue("M1")
    M_1("M1"),
    @XmlEnumValue("M2")
    M_2("M2"),
    @XmlEnumValue("M3")
    M_3("M3"),
    @XmlEnumValue("M4")
    M_4("M4"),
    @XmlEnumValue("M5")
    M_5("M5"),
    @XmlEnumValue("M6")
    M_6("M6"),
    @XmlEnumValue("M9")
    M_9("M9"),
    @XmlEnumValue("Y1")
    Y_1("Y1");
    private final String value;

    TenorConstants(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static TenorConstants fromValue(String v) {
        for (TenorConstants c: TenorConstants.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
