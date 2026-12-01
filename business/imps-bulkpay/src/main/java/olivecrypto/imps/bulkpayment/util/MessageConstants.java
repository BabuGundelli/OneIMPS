package olivecrypto.imps.bulkpayment.util;

public class MessageConstants {
	public static final String HEAD_VER = "2.0";
	public static final String HEAD_PRODTYPE = "IMPS";

	public static final String TXN_REFURL = "https://www.npci.org.in/";
	public static final String TXN_REFCATEGORY = "00";
	public static final String TXN_TYPE = "PAY";
	public static final String TXN_PURPOSE = "00";
	public static final String TXN_INITIATIONMODE = "00";
	public static final String TXN_INITIATIONMODE_FIR ="12";
	public static final String PAYER_ADDR = "";
	public static final String PAYER_SEQNUM = "1";
	public static final String PAYER_TYPE = "PERSON";

	public static final String INFO_TYPE = "BANK";
	public static final String INFO_VERIFIEDADDRESS = "TRUE";

	public static final String DEVICE_TYPE = "MOB";

	public static final String AC_ADDRTYPE = "MOBILE";

	public static final String AMOUNT_CURR = "INR";

	public static final String PAYEES_SEQNUM = "1";
	public static final String PAYEES_CODE = "0000";
	public static final String PAYEES_TYPE = "PERSON";
	
	public static final String BULK_TXN_PURPOSE = "89";
}
