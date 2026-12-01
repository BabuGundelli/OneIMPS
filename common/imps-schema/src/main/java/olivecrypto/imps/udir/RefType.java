package olivecrypto.imps.udir;
 
import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;
 
 
/**
* &lt;p&gt;Java class for refType.
*
* &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
* &lt;pre&gt;
* &amp;lt;simpleType name="refType"&amp;gt;
*   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
*     &amp;lt;enumeration value="PAYER"/&amp;gt;
*     &amp;lt;enumeration value="PAYEE"/&amp;gt;
*     &amp;lt;enumeration value="BENEFICIARY"/&amp;gt;
*     &amp;lt;enumeration value="REMITTER"/&amp;gt;
*   &amp;lt;/restriction&amp;gt;
* &amp;lt;/simpleType&amp;gt;
* &lt;/pre&gt;
*
*/
@XmlType(name = "refType")
@XmlEnum
public enum RefType {
	    PAYER,
	    PAYEE,
	    BENEFICIARY,
	    REMITTER,
	    TXN,
	    ADJ;
 
 
    public String value() {
        return name();
    }
 
    public static RefType fromValue(String v) {
        return valueOf(v);
    }
 
}