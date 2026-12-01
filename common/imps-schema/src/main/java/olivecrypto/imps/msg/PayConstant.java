
package olivecrypto.imps.msg;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * &lt;p&gt;Java class for payConstant.
 * 
 * &lt;p&gt;The following schema fragment specifies the expected content contained within this class.
 * &lt;pre&gt;
 * &amp;lt;simpleType name="payConstant"&amp;gt;
 *   &amp;lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&amp;gt;
 *     &amp;lt;enumeration value="PAY"/&amp;gt;
 *     &amp;lt;enumeration value="COLLECT"/&amp;gt;
 *     &amp;lt;enumeration value="REVERSAL"/&amp;gt;
 *     &amp;lt;enumeration value="REFUND"/&amp;gt;
 *     &amp;lt;enumeration value="CREDIT"/&amp;gt;
 *     &amp;lt;enumeration value="DEBIT"/&amp;gt;
 *     &amp;lt;enumeration value="BAL"/&amp;gt;
 *     &amp;lt;enumeration value="ListPsp"/&amp;gt;
 *     &amp;lt;enumeration value="ListAccPvd"/&amp;gt;
 *     &amp;lt;enumeration value="ListKeys"/&amp;gt;
 *     &amp;lt;enumeration value="GetToken"/&amp;gt;
 *     &amp;lt;enumeration value="ListAccount"/&amp;gt;
 *     &amp;lt;enumeration value="ListVae"/&amp;gt;
 *     &amp;lt;enumeration value="ManageVae"/&amp;gt;
 *     &amp;lt;enumeration value="ValAdd"/&amp;gt;
 *     &amp;lt;enumeration value="SetCre"/&amp;gt;
 *     &amp;lt;enumeration value="ReqRegMob"/&amp;gt;
 *     &amp;lt;enumeration value="ResetRegMob"/&amp;gt;
 *     &amp;lt;enumeration value="ChkTxn"/&amp;gt;
 *     &amp;lt;enumeration value="Otp"/&amp;gt;
 *     &amp;lt;enumeration value="BalEnq"/&amp;gt;
 *     &amp;lt;enumeration value="Hbt"/&amp;gt;
 *     &amp;lt;enumeration value="PendingMsg"/&amp;gt;
 *     &amp;lt;enumeration value="TxnConfirmation"/&amp;gt;
 *     &amp;lt;enumeration value="CREATE"/&amp;gt;
 *     &amp;lt;enumeration value="REVOKE"/&amp;gt;
 *     &amp;lt;enumeration value="UPDATE"/&amp;gt;
 *     &amp;lt;enumeration value="ListPSPKeys"/&amp;gt;
 *     &amp;lt;enumeration value="BalChk"/&amp;gt;
 *     &amp;lt;enumeration value="ReqActivation"/&amp;gt;
 *     &amp;lt;enumeration value="International"/&amp;gt;
 *     &amp;lt;enumeration value="UPI Services"/&amp;gt;
 *     &amp;lt;enumeration value="IntlQr"/&amp;gt;
 *     &amp;lt;enumeration value="QrVal"/&amp;gt;
 *     &amp;lt;enumeration value="ReqFxRate"/&amp;gt;
 *     &amp;lt;enumeration value="RespFxRate"/&amp;gt;
 *     &amp;lt;enumeration value="Booking"/&amp;gt;
 *     &amp;lt;enumeration value="ValCust"/&amp;gt;
 *     &amp;lt;enumeration value="MandateNotification"/&amp;gt;
 *     &amp;lt;enumeration value="FETCH"/&amp;gt;
 *     &amp;lt;enumeration value="RespKyc"/&amp;gt;
 *     &amp;lt;enumeration value="ReqKyc"/&amp;gt;
 *     &amp;lt;enumeration value="AUTH"/&amp;gt;
 *     &amp;lt;enumeration value="PAUSE"/&amp;gt;
 *     &amp;lt;enumeration value="UNPAUSE"/&amp;gt;
 *     &amp;lt;enumeration value="VR"/&amp;gt;
 *     &amp;lt;enumeration value="ChkBankStatus"/&amp;gt;
 *     &amp;lt;enumeration value="NameEnq"/&amp;gt;
 *     &amp;lt;enumeration value="MiniStmt"/&amp;gt;
 *     &amp;lt;enumeration value="BFD"/&amp;gt;
 *     &amp;lt;enumeration value="BIO-AUTH"/&amp;gt;
 *     &amp;lt;enumeration value="DEMO-AUTH"/&amp;gt;
 *     &amp;lt;enumeration value="REQ-OTP"/&amp;gt;
 *     &amp;lt;enumeration value="ADVICE"/&amp;gt;
 *     &amp;lt;enumeration value="OTP-AUTH-UPDATE"/&amp;gt;
 *     &amp;lt;enumeration value="EKYC"/&amp;gt;
 *     &amp;lt;enumeration value="TKN"/&amp;gt;
 *     &amp;lt;enumeration value="PAUSE"/&amp;gt;
 *     &amp;lt;enumeration value="UNPAUSE"/&amp;gt;
 *     &amp;lt;enumeration value="COMPLAINT"/&amp;gt;
 *     &amp;lt;enumeration value="DISPUTE"/&amp;gt;
 *     &amp;lt;enumeration value="STATUSUPDATE"/&amp;gt;
 *     &amp;lt;enumeration value="CHKSTATUS"/&amp;gt;
 *     &amp;lt;enumeration value="STATUS"/&amp;gt;
 *     &amp;lt;enumeration value="AUTOUPDATE"/&amp;gt;
 *     &amp;lt;enumeration value="BACKOFFICE"/&amp;gt;
 *     &amp;lt;enumeration value="ITD"/&amp;gt;
 *     &amp;lt;enumeration value="CMREGISTRATION"/&amp;gt;
 *     &amp;lt;enumeration value="CHECK"/&amp;gt;
 *     &amp;lt;enumeration value="HISTORY"/&amp;gt;
 *     &amp;lt;enumeration value="FetchDetails"/&amp;gt;
 *   &amp;lt;/restriction&amp;gt;
 * &amp;lt;/simpleType&amp;gt;
 * &lt;/pre&gt;
 * 
 */
@XmlType(name = "payConstant")
@XmlEnum
public enum PayConstant {

    PAY("PAY"),
    COLLECT("COLLECT"),
    REVERSAL("REVERSAL"),
    REFUND("REFUND"),
    CREDIT("CREDIT"),
    DEBIT("DEBIT"),
    BAL("BAL"),
    @XmlEnumValue("ListPsp")
    LIST_PSP("ListPsp"),
    @XmlEnumValue("ListAccPvd")
    LIST_ACC_PVD("ListAccPvd"),
    @XmlEnumValue("ListKeys")
    LIST_KEYS("ListKeys"),
    @XmlEnumValue("GetToken")
    GET_TOKEN("GetToken"),
    @XmlEnumValue("ListAccount")
    LIST_ACCOUNT("ListAccount"),
    @XmlEnumValue("ListVae")
    LIST_VAE("ListVae"),
    @XmlEnumValue("ManageVae")
    MANAGE_VAE("ManageVae"),
    @XmlEnumValue("ValAdd")
    VAL_ADD("ValAdd"),
    @XmlEnumValue("SetCre")
    SET_CRE("SetCre"),
    @XmlEnumValue("ReqRegMob")
    REQ_REG_MOB("ReqRegMob"),
    @XmlEnumValue("ResetRegMob")
    RESET_REG_MOB("ResetRegMob"),
    @XmlEnumValue("ChkTxn")
    CHK_TXN("ChkTxn"),
    @XmlEnumValue("Otp")
    OTP("Otp"),
    @XmlEnumValue("BalEnq")
    BAL_ENQ("BalEnq"),
    @XmlEnumValue("Hbt")
    HBT("Hbt"),
    @XmlEnumValue("PendingMsg")
    PENDING_MSG("PendingMsg"),
    @XmlEnumValue("TxnConfirmation")
    TXN_CONFIRMATION("TxnConfirmation"),
    CREATE("CREATE"),
    REVOKE("REVOKE"),
    UPDATE("UPDATE"),
    @XmlEnumValue("ListPSPKeys")
    LIST_PSP_KEYS("ListPSPKeys"),
    @XmlEnumValue("BalChk")
    BAL_CHK("BalChk"),
    @XmlEnumValue("ReqActivation")
    REQ_ACTIVATION("ReqActivation"),
    @XmlEnumValue("International")
    INTERNATIONAL("International"),
    @XmlEnumValue("UPI Services")
    UPI_SERVICES("UPI Services"),
    @XmlEnumValue("IntlQr")
    INTL_QR("IntlQr"),
    @XmlEnumValue("QrVal")
    QR_VAL("QrVal"),
    @XmlEnumValue("ReqFxRate")
    REQ_FX_RATE("ReqFxRate"),
    @XmlEnumValue("RespFxRate")
    RESP_FX_RATE("RespFxRate"),
    @XmlEnumValue("Booking")
    BOOKING("Booking"),
    @XmlEnumValue("ValCust")
    VAL_CUST("ValCust"),
    @XmlEnumValue("MandateNotification")
    MANDATE_NOTIFICATION("MandateNotification"),
    FETCH("FETCH"),
    @XmlEnumValue("RespKyc")
    RESP_KYC("RespKyc"),
    @XmlEnumValue("ReqKyc")
    REQ_KYC("ReqKyc"),
    AUTH("AUTH"),
    PAUSE("PAUSE"),
    UNPAUSE("UNPAUSE"),
    VR("VR"),
    @XmlEnumValue("ChkBankStatus")
    CHK_BANK_STATUS("ChkBankStatus"),
    @XmlEnumValue("NameEnq")
    NAME_ENQ("NameEnq"),
    @XmlEnumValue("MiniStmt")
    MINI_STMT("MiniStmt"),
    BFD("BFD"),
    @XmlEnumValue("BIO-AUTH")
    BIO_AUTH("BIO-AUTH"),
    @XmlEnumValue("DEMO-AUTH")
    DEMO_AUTH("DEMO-AUTH"),
    @XmlEnumValue("REQ-OTP")
    REQ_OTP("REQ-OTP"),
    ADVICE("ADVICE"),
    @XmlEnumValue("OTP-AUTH-UPDATE")
    OTP_AUTH_UPDATE("OTP-AUTH-UPDATE"),
    EKYC("EKYC"),
    TKN("TKN"),
    COMPLAINT("COMPLAINT"),
    DISPUTE("DISPUTE"),
    STATUSUPDATE("STATUSUPDATE"),
    CHKSTATUS("CHKSTATUS"),
    STATUS("STATUS"),
    AUTOUPDATE("AUTOUPDATE"),
    BACKOFFICE("BACKOFFICE"),
    @XmlEnumValue("DisputeStatusChk")
    DISPUTE_STATUS_CHK("DisputeStatusChk"),
    @XmlEnumValue("AutoUpdateStatusChk")
    AUTO_UPDATE_STATUS_CHK("AutoUpdateStatusChk"),
    ITD("ITD"),
    CMREGISTRATION("CMREGISTRATION"),
    CHECK("CHECK"),
    HISTORY("HISTORY"),
    @XmlEnumValue("FetchDetails")
    FETCH_DETAILS("FetchDetails");
    private final String value;

    PayConstant(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PayConstant fromValue(String v) {
        for (PayConstant c: PayConstant.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
