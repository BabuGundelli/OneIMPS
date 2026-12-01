
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for hbtMsgType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="hbtMsgType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="EOD"/&amp;gt;
 *     &amp;lt;enumeration value="ALIVE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "hbtMsgType")
@XmlEnum
public enum HbtMsgType {

    EOD,
    ALIVE;

    public String value() {
        return name();
    }

    public static HbtMsgType fromValue(String v) {
        return valueOf(v);
    }

}
