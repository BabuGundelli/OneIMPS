
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for expireRuleConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="expireRuleConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="EXPIREAFTER"/&amp;gt;
 *     &amp;lt;enumeration value="MINAMOUNT"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "expireRuleConstant")
@XmlEnum
public enum ExpireRuleConstant {

    EXPIREAFTER,
    MINAMOUNT;

    public String value() {
        return name();
    }

    public static ExpireRuleConstant fromValue(String v) {
        return valueOf(v);
    }

}
