
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for channelType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="channelType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="BRANCH"/&amp;gt;
 *     &amp;lt;enumeration value="MOBILE"/&amp;gt;
 *     &amp;lt;enumeration value="INB"/&amp;gt;
 *     &amp;lt;enumeration value="CHQ"/&amp;gt;
 *     &amp;lt;enumeration value="ATM"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "channelType")
@XmlEnum
public enum ChannelType {

    BRANCH,
    MOBILE,
    INB,
    CHQ,
    ATM;

    public String value() {
        return name();
    }

    public static ChannelType fromValue(String v) {
        return valueOf(v);
    }

}
