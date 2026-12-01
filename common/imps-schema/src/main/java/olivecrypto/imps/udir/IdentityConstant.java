
package olivecrypto.imps.udir;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for identityConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="identityConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAN"/&amp;gt;
 *     &amp;lt;enumeration value="BANK"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR"/&amp;gt;
 *     &amp;lt;enumeration value="ACCOUNT"/&amp;gt;
 *     &amp;lt;enumeration value="GSTIN"/&amp;gt;
 *     &amp;lt;enumeration value="PASSPORT"/&amp;gt;
 *     &amp;lt;enumeration value="VOTERID"/&amp;gt;
 *     &amp;lt;enumeration value="DRIVINGLICENSE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "identityConstant")
@XmlEnum
public enum IdentityConstant {

    PAN,
    BANK,
    AADHAAR,
    ACCOUNT,
    GSTIN,
    PASSPORT,
    VOTERID,
    DRIVINGLICENSE;

    public String value() {
        return name();
    }

    public static IdentityConstant fromValue(String v) {
        return valueOf(v);
    }

}
