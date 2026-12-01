
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for MobRegDetailsNameType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="MobRegDetailsNameType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="MOBILE"/&amp;gt;
 *     &amp;lt;enumeration value="CARDDIGITS"/&amp;gt;
 *     &amp;lt;enumeration value="EXPDATE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "MobRegDetailsNameType")
@XmlEnum
public enum MobRegDetailsNameType {

    MOBILE,
    CARDDIGITS,
    EXPDATE;

    public String value() {
        return name();
    }

    public static MobRegDetailsNameType fromValue(String v) {
        return valueOf(v);
    }

}
