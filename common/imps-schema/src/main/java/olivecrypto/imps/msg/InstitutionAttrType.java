
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for institutionAttrType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="institutionAttrType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="MTO"/&amp;gt;
 *     &amp;lt;enumeration value="BANK"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "institutionAttrType")
@XmlEnum
public enum InstitutionAttrType {

    MTO,
    BANK;

    public String value() {
        return name();
    }

    public static InstitutionAttrType fromValue(String v) {
        return valueOf(v);
    }

}
