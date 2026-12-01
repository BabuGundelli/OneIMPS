
package olivecrypto.imps.udir;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for accountDetailType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="accountDetailType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="IIN"/&amp;gt;
 *     &amp;lt;enumeration value="UIDNUM"/&amp;gt;
 *     &amp;lt;enumeration value="IFSC"/&amp;gt;
 *     &amp;lt;enumeration value="ACTYPE"/&amp;gt;
 *     &amp;lt;enumeration value="ACNUM"/&amp;gt;
 *     &amp;lt;enumeration value="MMID"/&amp;gt;
 *     &amp;lt;enumeration value="MOBNUM"/&amp;gt;
 *     &amp;lt;enumeration value="CARDNUM"/&amp;gt;
 *     &amp;lt;enumeration value="CREDIT"/&amp;gt;
 *     &amp;lt;enumeration value="PPIWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="BANKWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="SEMICLOSEDBANKWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="SEMICLOSEDPPIWALLET"/&amp;gt;
 *     &amp;lt;enumeration value="NRO"/&amp;gt;
 *     &amp;lt;enumeration value="UIDTOKEN"/&amp;gt;
 *     &amp;lt;enumeration value="VID"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "accountDetailType")
@XmlEnum
public enum AccountDetailType {

    IIN,
    UIDNUM,
    IFSC,
    ACTYPE,
    ACNUM,
    MMID,
    MOBNUM,
    CARDNUM,
    CREDIT,
    PPIWALLET,
    BANKWALLET,
    SEMICLOSEDBANKWALLET,
    SEMICLOSEDPPIWALLET,
    NRO,
    UIDTOKEN,
    VID;

    public String value() {
        return name();
    }

    public static AccountDetailType fromValue(String v) {
        return valueOf(v);
    }

}
