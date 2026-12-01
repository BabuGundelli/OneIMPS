
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for accountNatureType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="accountNatureType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="SINGLE"/&amp;gt;
 *     &amp;lt;enumeration value="JOINT"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "accountNatureType")
@XmlEnum
public enum AccountNatureType {

    SINGLE,
    JOINT;

    public String value() {
        return name();
    }

    public static AccountNatureType fromValue(String v) {
        return valueOf(v);
    }

}
