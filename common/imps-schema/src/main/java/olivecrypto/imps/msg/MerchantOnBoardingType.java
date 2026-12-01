
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for merchantOnBoardingType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="merchantOnBoardingType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="BANK"/&amp;gt;
 *     &amp;lt;enumeration value="AGGREGATOR"/&amp;gt;
 *     &amp;lt;enumeration value="NETWORK"/&amp;gt;
 *     &amp;lt;enumeration value="TPAP"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "merchantOnBoardingType")
@XmlEnum
public enum MerchantOnBoardingType {

    BANK,
    AGGREGATOR,
    NETWORK,
    TPAP;

    public String value() {
        return name();
    }

    public static MerchantOnBoardingType fromValue(String v) {
        return valueOf(v);
    }

}
