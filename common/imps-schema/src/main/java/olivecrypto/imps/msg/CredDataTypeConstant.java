
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for credDataTypeConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="credDataTypeConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="Alphanumeric"/&amp;gt;
 *     &amp;lt;enumeration value="Numeric"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "credDataTypeConstant")
@XmlEnum
public enum CredDataTypeConstant {

    @XmlEnumValue("Alphanumeric")
    ALPHANUMERIC("Alphanumeric"),
    @XmlEnumValue("Numeric")
    NUMERIC("Numeric");
    private final String value;

    CredDataTypeConstant(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CredDataTypeConstant fromValue(String v) {
        for (CredDataTypeConstant c: CredDataTypeConstant.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
