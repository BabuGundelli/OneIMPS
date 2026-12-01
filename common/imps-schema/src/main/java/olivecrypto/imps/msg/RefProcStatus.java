
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for refProcStatus.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="refProcStatus"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="COMPLETED"/&amp;gt;
 *     &amp;lt;enumeration value="TIMEOUT"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "refProcStatus")
@XmlEnum
public enum RefProcStatus {

    COMPLETED,
    TIMEOUT;

    public String value() {
        return name();
    }

    public static RefProcStatus fromValue(String v) {
        return valueOf(v);
    }

}
