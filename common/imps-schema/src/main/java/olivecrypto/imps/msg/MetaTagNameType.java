
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for metaTagNameType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="metaTagNameType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAYREQSTART"/&amp;gt;
 *     &amp;lt;enumeration value="PAYREQEND"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "metaTagNameType")
@XmlEnum
public enum MetaTagNameType {

    PAYREQSTART,
    PAYREQEND;

    public String value() {
        return name();
    }

    public static MetaTagNameType fromValue(String v) {
        return valueOf(v);
    }

}
