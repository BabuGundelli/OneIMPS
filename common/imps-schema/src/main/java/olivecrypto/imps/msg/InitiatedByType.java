
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for initiatedByType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="initiatedByType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAYER"/&amp;gt;
 *     &amp;lt;enumeration value="PAYEE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "initiatedByType")
@XmlEnum
public enum InitiatedByType {

    PAYER,
    PAYEE;

    public String value() {
        return name();
    }

    public static InitiatedByType fromValue(String v) {
        return valueOf(v);
    }

}
