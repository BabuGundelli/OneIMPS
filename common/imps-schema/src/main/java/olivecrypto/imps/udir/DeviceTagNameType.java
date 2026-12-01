
package olivecrypto.imps.udir;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for deviceTagNameType.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="deviceTagNameType"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="MOBILE"/&amp;gt;
 *     &amp;lt;enumeration value="GEOCODE"/&amp;gt;
 *     &amp;lt;enumeration value="LOCATION"/&amp;gt;
 *     &amp;lt;enumeration value="IP"/&amp;gt;
 *     &amp;lt;enumeration value="TYPE"/&amp;gt;
 *     &amp;lt;enumeration value="ID"/&amp;gt;
 *     &amp;lt;enumeration value="OS"/&amp;gt;
 *     &amp;lt;enumeration value="APP"/&amp;gt;
 *     &amp;lt;enumeration value="CAPABILITY"/&amp;gt;
 *     &amp;lt;enumeration value="TELECOM"/&amp;gt;
 *     &amp;lt;enumeration value="cardAccpTrId"/&amp;gt;
 *     &amp;lt;enumeration value="cardAccIdCode"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "deviceTagNameType")
@XmlEnum
public enum DeviceTagNameType {

    MOBILE("MOBILE"),
    GEOCODE("GEOCODE"),
    LOCATION("LOCATION"),
    IP("IP"),
    TYPE("TYPE"),
    ID("ID"),
    OS("OS"),
    APP("APP"),
    CAPABILITY("CAPABILITY"),
    TELECOM("TELECOM"),
    @XmlEnumValue("cardAccpTrId")
    CARD_ACCP_TR_ID("cardAccpTrId"),
    @XmlEnumValue("cardAccIdCode")
    CARD_ACC_ID_CODE("cardAccIdCode");
    private final String value;

    DeviceTagNameType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static DeviceTagNameType fromValue(String v) {
        for (DeviceTagNameType c: DeviceTagNameType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
