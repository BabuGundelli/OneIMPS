
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for amountSplitConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="amountSplitConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PURCHASE"/&amp;gt;
 *     &amp;lt;enumeration value="CASHBACK"/&amp;gt;
 *     &amp;lt;enumeration value="PARAMOUNT"/&amp;gt;
 *     &amp;lt;enumeration value="GST"/&amp;gt;
 *     &amp;lt;enumeration value="CGST"/&amp;gt;
 *     &amp;lt;enumeration value="SGST"/&amp;gt;
 *     &amp;lt;enumeration value="IGST"/&amp;gt;
 *     &amp;lt;enumeration value="CESS"/&amp;gt;
 *     &amp;lt;enumeration value="GSTINCENTIVE"/&amp;gt;
 *     &amp;lt;enumeration value="GSTPCT"/&amp;gt;
 *     &amp;lt;enumeration value="TIPS"/&amp;gt;
 *     &amp;lt;enumeration value="CONFEE"/&amp;gt;
 *     &amp;lt;enumeration value="DISCPCT"/&amp;gt;
 *     &amp;lt;enumeration value="CONPCT"/&amp;gt;
 *     &amp;lt;enumeration value="DISCOUNT"/&amp;gt;
 *     &amp;lt;enumeration value="baseAmount"/&amp;gt;
 *     &amp;lt;enumeration value="baseCurr"/&amp;gt;
 *     &amp;lt;enumeration value="FX"/&amp;gt;
 *     &amp;lt;enumeration value="Mkup"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "amountSplitConstant")
@XmlEnum
public enum AmountSplitConstant {

    PURCHASE("PURCHASE"),
    CASHBACK("CASHBACK"),
    PARAMOUNT("PARAMOUNT"),
    GST("GST"),
    CGST("CGST"),
    SGST("SGST"),
    IGST("IGST"),
    CESS("CESS"),
    GSTINCENTIVE("GSTINCENTIVE"),
    GSTPCT("GSTPCT"),
    TIPS("TIPS"),
    CONFEE("CONFEE"),
    DISCPCT("DISCPCT"),
    CONPCT("CONPCT"),
    DISCOUNT("DISCOUNT"),
    @XmlEnumValue("baseAmount")
    BASE_AMOUNT("baseAmount"),
    @XmlEnumValue("baseCurr")
    BASE_CURR("baseCurr"),
    FX("FX"),
    @XmlEnumValue("Mkup")
    MKUP("Mkup");
    private final String value;

    AmountSplitConstant(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static AmountSplitConstant fromValue(String v) {
        for (AmountSplitConstant c: AmountSplitConstant.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
