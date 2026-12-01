
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for dealtTypeType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="dealtTypeType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="SPOT"/&amp;gt;
 *     &amp;lt;enumeration value="FORWARD"/&amp;gt;
 *     &amp;lt;enumeration value="NDF"/&amp;gt;
 *     &amp;lt;enumeration value="SWAPS"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "dealtTypeType")
@XmlEnum
public enum DealtTypeType {

    SPOT,
    FORWARD,
    NDF,
    SWAPS;

    public String value() {
        return name();
    }

    public static DealtTypeType fromValue(String v) {
        return valueOf(v);
    }

}
