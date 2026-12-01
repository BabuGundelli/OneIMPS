
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for recurrencePatternType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="recurrencePatternType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="ONETIME"/&amp;gt;
 *     &amp;lt;enumeration value="DAILY"/&amp;gt;
 *     &amp;lt;enumeration value="WEEKLY"/&amp;gt;
 *     &amp;lt;enumeration value="FORTNIGHTLY"/&amp;gt;
 *     &amp;lt;enumeration value="MONTHLY"/&amp;gt;
 *     &amp;lt;enumeration value="BIMONTHLY"/&amp;gt;
 *     &amp;lt;enumeration value="QUARTERLY"/&amp;gt;
 *     &amp;lt;enumeration value="HALFYEARLY"/&amp;gt;
 *     &amp;lt;enumeration value="YEARLY"/&amp;gt;
 *     &amp;lt;enumeration value="ASPRESENTED"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "recurrencePatternType")
@XmlEnum
public enum RecurrencePatternType {

    ONETIME,
    DAILY,
    WEEKLY,
    FORTNIGHTLY,
    MONTHLY,
    BIMONTHLY,
    QUARTERLY,
    HALFYEARLY,
    YEARLY,
    ASPRESENTED;

    public String value() {
        return name();
    }

    public static RecurrencePatternType fromValue(String v) {
        return valueOf(v);
    }

}
