
package olivecrypto.imps.udir;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for whiteListedConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="whiteListedConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="TRUE"/&amp;gt;
 *     &amp;lt;enumeration value="FALSE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "whiteListedConstant")
@XmlEnum
public enum WhiteListedConstant {

    TRUE,
    FALSE;

    public String value() {
        return name();
    }

    public static WhiteListedConstant fromValue(String v) {
        return valueOf(v);
    }

}
