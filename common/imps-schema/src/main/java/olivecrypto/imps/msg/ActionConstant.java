
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for actionConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="actionConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="Activation"/&amp;gt;
 *     &amp;lt;enumeration value="Update"/&amp;gt;
 *     &amp;lt;enumeration value="Deactivation"/&amp;gt;
 *     &amp;lt;enumeration value="Query"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "actionConstant")
@XmlEnum
public enum ActionConstant {

    @XmlEnumValue("Activation")
    ACTIVATION("Activation"),
    @XmlEnumValue("Update")
    UPDATE("Update"),
    @XmlEnumValue("Deactivation")
    DEACTIVATION("Deactivation"),
    @XmlEnumValue("Query")
    QUERY("Query");
    private final String value;

    ActionConstant(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ActionConstant fromValue(String v) {
        for (ActionConstant c: ActionConstant.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
