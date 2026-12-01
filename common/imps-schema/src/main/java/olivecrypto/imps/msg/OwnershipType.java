
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for ownershipType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="ownershipType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PROPRIETARY"/&amp;gt;
 *     &amp;lt;enumeration value="PARTNERSHIP"/&amp;gt;
 *     &amp;lt;enumeration value="PRIVATE"/&amp;gt;
 *     &amp;lt;enumeration value="PUBLIC"/&amp;gt;
 *     &amp;lt;enumeration value="OTHERS"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "ownershipType")
@XmlEnum
public enum OwnershipType {

    PROPRIETARY,
    PARTNERSHIP,
    PRIVATE,
    PUBLIC,
    OTHERS;

    public String value() {
        return name();
    }

    public static OwnershipType fromValue(String v) {
        return valueOf(v);
    }

}
