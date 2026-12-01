
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for idDetailType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="idDetailType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="ACNUM"/&amp;gt;
 *     &amp;lt;enumeration value="MASKNAME"/&amp;gt;
 *     &amp;lt;enumeration value="IFSC"/&amp;gt;
 *     &amp;lt;enumeration value="ACTYPE"/&amp;gt;
 *     &amp;lt;enumeration value="ACNATURE"/&amp;gt;
 *     &amp;lt;enumeration value="ACHOLDER"/&amp;gt;
 *     &amp;lt;enumeration value="CODE"/&amp;gt;
 *     &amp;lt;enumeration value="TYPE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "idDetailType")
@XmlEnum
public enum IdDetailType {

    ACNUM,
    MASKNAME,
    IFSC,
    ACTYPE,
    ACNATURE,
    ACHOLDER,
    CODE,
    TYPE;

    public String value() {
        return name();
    }

    public static IdDetailType fromValue(String v) {
        return valueOf(v);
    }

}
