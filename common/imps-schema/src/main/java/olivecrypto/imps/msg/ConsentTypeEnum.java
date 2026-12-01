
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for consentTypeEnum.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="consentTypeEnum"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAN"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAARTOKEN "/&amp;gt;
 *     &amp;lt;enumeration value="PASSPORT"/&amp;gt;
 *     &amp;lt;enumeration value="VOTERID"/&amp;gt;
 *     &amp;lt;enumeration value="DRIVINGLICENSE"/&amp;gt;
 *     &amp;lt;enumeration value="GSTIN"/&amp;gt;
 *     &amp;lt;enumeration value="NUMERICID"/&amp;gt;
 *     &amp;lt;enumeration value="MOBILE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "consentTypeEnum")
@XmlEnum
public enum ConsentTypeEnum {

    PAN("PAN"),
    AADHAAR("AADHAAR"),
    @XmlEnumValue("AADHAARTOKEN ")
    AADHAARTOKEN("AADHAARTOKEN "),
    PASSPORT("PASSPORT"),
    VOTERID("VOTERID"),
    DRIVINGLICENSE("DRIVINGLICENSE"),
    GSTIN("GSTIN"),
    NUMERICID("NUMERICID"),
    MOBILE("MOBILE");
    private final String value;

    ConsentTypeEnum(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static ConsentTypeEnum fromValue(String v) {
        for (ConsentTypeEnum c: ConsentTypeEnum.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
