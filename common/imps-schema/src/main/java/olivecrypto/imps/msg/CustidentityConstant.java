
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for custidentityConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="custidentityConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAN"/&amp;gt;
 *     &amp;lt;enumeration value="VOTERID"/&amp;gt;
 *     &amp;lt;enumeration value="DRIVINGLICENSE"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR"/&amp;gt;
 *     &amp;lt;enumeration value="UMN"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "custidentityConstant")
@XmlEnum
public enum CustidentityConstant {

    PAN,
    VOTERID,
    DRIVINGLICENSE,
    AADHAAR,
    UMN;

    public String value() {
        return name();
    }

    public static CustidentityConstant fromValue(String v) {
        return valueOf(v);
    }

}
