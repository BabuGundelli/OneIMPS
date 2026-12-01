
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for regIdStatusType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="regIdStatusType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="BLOCKED"/&amp;gt;
 *     &amp;lt;enumeration value="ACTIVE"/&amp;gt;
 *     &amp;lt;enumeration value="INACTIVE"/&amp;gt;
 *     &amp;lt;enumeration value="NEW"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "regIdStatusType")
@XmlEnum
public enum RegIdStatusType {

    BLOCKED,
    ACTIVE,
    INACTIVE,
    NEW;

    public String value() {
        return name();
    }

    public static RegIdStatusType fromValue(String v) {
        return valueOf(v);
    }

}
