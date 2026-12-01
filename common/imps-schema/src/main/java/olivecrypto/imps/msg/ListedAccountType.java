
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for listedAccountType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="listedAccountType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="SAVINGS"/&amp;gt;
 *     &amp;lt;enumeration value="CURRENT"/&amp;gt;
 *     &amp;lt;enumeration value="DEFAULT"/&amp;gt;
 *     &amp;lt;enumeration value="NRE"/&amp;gt;
 *     &amp;lt;enumeration value="NRO"/&amp;gt;
 *     &amp;lt;enumeration value="CREDIT"/&amp;gt;
 *     &amp;lt;enumeration value="PPIWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="BANKWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="SEMICLOSEDBANKWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="SEMICLOSEDPPIWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="SOD"/&amp;gt;
 *     &amp;lt;enumeration value="UOD"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "listedAccountType")
@XmlEnum
public enum ListedAccountType {

    SAVINGS,
    CURRENT,
    DEFAULT,
    NRE,
    NRO,
    CREDIT,
    CASHCREDIT,
    CREDITCARD,
    OVERDRAFT,
    LOAN,
    PPIWALLET,
    BANKWALLET,
    SEMICLOSEDBANKWALLET,
    SEMICLOSEDPPIWALLET,
    SOD,
    UOD;

    public String value() {
        return name();
    }

    public static ListedAccountType fromValue(String v) {
        return valueOf(v);
    }

}
