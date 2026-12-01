
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for institutionOrginatorType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="institutionOrginatorType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="INDIVIDUAL"/&amp;gt;
 *     &amp;lt;enumeration value="COMPANY"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "institutionOrginatorType")
@XmlEnum
public enum InstitutionOrginatorType {

    INDIVIDUAL,
    COMPANY;

    public String value() {
        return name();
    }

    public static InstitutionOrginatorType fromValue(String v) {
        return valueOf(v);
    }

}
