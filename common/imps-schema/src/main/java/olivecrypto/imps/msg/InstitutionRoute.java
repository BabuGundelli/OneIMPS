
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for institutionRoute.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="institutionRoute"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="MTSS"/&amp;gt;
 *     &amp;lt;enumeration value="RDA"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "institutionRoute")
@XmlEnum
public enum InstitutionRoute {

    MTSS,
    RDA;

    public String value() {
        return name();
    }

    public static InstitutionRoute fromValue(String v) {
        return valueOf(v);
    }

}
