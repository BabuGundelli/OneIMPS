
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for credSubType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="credSubType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="IIR"/&amp;gt;
 *     &amp;lt;enumeration value="FMR"/&amp;gt;
 *     &amp;lt;enumeration value="FIR"/&amp;gt;
 *     &amp;lt;enumeration value="OTP"/&amp;gt;
 *     &amp;lt;enumeration value="SMS"/&amp;gt;
 *     &amp;lt;enumeration value="EMAIL"/&amp;gt;
 *     &amp;lt;enumeration value="HOTP"/&amp;gt;
 *     &amp;lt;enumeration value="TOTP"/&amp;gt;
 *     &amp;lt;enumeration value="MPIN"/&amp;gt;
 *     &amp;lt;enumeration value="ATMPIN"/&amp;gt;
 *     &amp;lt;enumeration value="CVV1"/&amp;gt;
 *     &amp;lt;enumeration value="CVV2"/&amp;gt;
 *     &amp;lt;enumeration value="EMV"/&amp;gt;
 *     &amp;lt;enumeration value="initial"/&amp;gt;
 *     &amp;lt;enumeration value="reset"/&amp;gt;
 *     &amp;lt;enumeration value="rotate"/&amp;gt;
 *     &amp;lt;enumeration value="NA"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR-BIO-FP"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR-BIO-IRIS"/&amp;gt;
 *     &amp;lt;enumeration value="AADHAAR-BIO-OTP"/&amp;gt;
 *     &amp;lt;enumeration value="DS"/&amp;gt;
 *     &amp;lt;enumeration value="CARDDETAILS"/&amp;gt;
 *     &amp;lt;enumeration value="FACEAUTH"/&amp;gt;
 *     &amp;lt;enumeration value="UIDAI-AUTH-CODE"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "credSubType")
@XmlEnum
public enum CredSubType {

    IIR("IIR"),
    FMR("FMR"),
    FIR("FIR"),
    OTP("OTP"),
    SMS("SMS"),
    EMAIL("EMAIL"),
    HOTP("HOTP"),
    TOTP("TOTP"),
    MPIN("MPIN"),
    ATMPIN("ATMPIN"),
    @XmlEnumValue("CVV1")
    CVV_1("CVV1"),
    @XmlEnumValue("CVV2")
    CVV_2("CVV2"),
    EMV("EMV"),
    @XmlEnumValue("initial")
    INITIAL("initial"),
    @XmlEnumValue("reset")
    RESET("reset"),
    @XmlEnumValue("rotate")
    ROTATE("rotate"),
    NA("NA"),
    @XmlEnumValue("AADHAAR-BIO-FP")
    AADHAAR_BIO_FP("AADHAAR-BIO-FP"),
    @XmlEnumValue("AADHAAR-BIO-IRIS")
    AADHAAR_BIO_IRIS("AADHAAR-BIO-IRIS"),
    @XmlEnumValue("AADHAAR-BIO-OTP")
    AADHAAR_BIO_OTP("AADHAAR-BIO-OTP"),
    DS("DS"),
    CARDDETAILS("CARDDETAILS"),
    FACEAUTH("FACEAUTH"),
    @XmlEnumValue("UIDAI-AUTH-CODE")
    UIDAI_AUTH_CODE("UIDAI-AUTH-CODE");
    private final String value;

    CredSubType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CredSubType fromValue(String v) {
        for (CredSubType c: CredSubType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
