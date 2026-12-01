
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for reqMsgType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="reqMsgType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="MOBILE"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "reqMsgType")
@XmlEnum
public enum ReqMsgType {

    MOBILE,
    AADHAAR;

    public String value() {
        return name();
    }

    public static ReqMsgType fromValue(String v) {
        return valueOf(v);
    }

}
