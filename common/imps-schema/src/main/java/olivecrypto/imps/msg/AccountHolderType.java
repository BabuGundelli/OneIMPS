
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for accountHolderType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="accountHolderType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PRIMARY"/&amp;gt;
 *     &amp;lt;enumeration value="SECONDARY"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "accountHolderType")
@XmlEnum
public enum AccountHolderType {

    PRIMARY,
    SECONDARY;

    public String value() {
        return name();
    }

    public static AccountHolderType fromValue(String v) {
        return valueOf(v);
    }

}
