
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for opType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="opType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="ADD"/&amp;gt;
 *     &amp;lt;enumeration value="MODIFY"/&amp;gt;
 *     &amp;lt;enumeration value="UPDATE"/&amp;gt;
 *     &amp;lt;enumeration value="REMOVE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "opType")
@XmlEnum
public enum OpType {

    ADD,
    MODIFY,
    UPDATE,
    REMOVE;

    public String value() {
        return name();
    }

    public static OpType fromValue(String v) {
        return valueOf(v);
    }

}
