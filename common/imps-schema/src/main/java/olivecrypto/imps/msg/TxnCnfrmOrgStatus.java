
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for txnCnfrmOrgStatus.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="txnCnfrmOrgStatus"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="SUCCESS"/&amp;gt;
 *     &amp;lt;enumeration value="FAILURE"/&amp;gt;
 *     &amp;lt;enumeration value="PENDING"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "txnCnfrmOrgStatus")
@XmlEnum
public enum TxnCnfrmOrgStatus {

    SUCCESS,
    FAILURE,
    PENDING;

    public String value() {
        return name();
    }

    public static TxnCnfrmOrgStatus fromValue(String v) {
        return valueOf(v);
    }

}
