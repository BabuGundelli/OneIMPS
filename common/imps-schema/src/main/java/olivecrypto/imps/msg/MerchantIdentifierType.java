
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for merchantIdentifierType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="merchantIdentifierType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="SMALL"/&amp;gt;
 *     &amp;lt;enumeration value="LARGE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "merchantIdentifierType")
@XmlEnum
public enum MerchantIdentifierType {

    SMALL,
    LARGE;

    public String value() {
        return name();
    }

    public static MerchantIdentifierType fromValue(String v) {
        return valueOf(v);
    }

}
