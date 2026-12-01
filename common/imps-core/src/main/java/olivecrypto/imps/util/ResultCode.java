package olivecrypto.imps.util;

public interface ResultCode {
	public static final String APPROVED = "00";
	public static final String INVALID_CARD_NUMBER = "03";
	public static final String INACTIVE_CARD = "39";
	public static final String INSUFFICIENT_FUNDS = "51";
	public static final String PIN_BLOCK_ERROR = "52";
	public static final String N0_CARD_FOUND = "54";
	public static final String INVALID_ACCOUNT = "56";
	public static final String ISSUER_INOPERATIVE = "91";
	public static final String SYSTEM_MALFUNCTION = "96";
	public static final String PIN_TRY_EXCEEDED = "57";
	public static final String INVALID_PIN = "58";
	public static final String INVALID_FP = "59";
	public static final String INVALID_TRANSACTION = "12";
	public static final String SUSPECTED_FRAUD = "ZI";
	
	public static final String CARD_FROZE = "33";
	public static final String INVALID_AMOUNT = "34";
	public static final String DATEGREATERTHAN5HRS = "FLD";
	public static final String INVALID_MAS = "M1";
	public static final String CUTOMER_TRANSACTION_LIMIT_EXCEEDED = "M2";
	public static final String ACCOUNT_FROZEN = "M3";
	public static final String NRE_ACCOUNT = "M4";
	public static final String CLOSED_ACCOUNT = "M5";
	public static final String OTP_TRANSACTION_LIMIT_EXCEEDED = "MH";
	public static final String INVALID_OTP = "M9";
	public static final String OTP_EXPIRED = "MZ";
	public static final String TRANSACTION_NOT_PERMITTED = "57";
	public static final String CBS_COMMUNICATIONS_FAILURE = "CU";
	public static final String DUPLICATE_TRANSACTION = "94";
	public static final String UNKNOWN_BENEFICIARY = "UB";
	public static final String TECHNICAL_ACCOUNT_BLOCKED = "TAB";
	public static final String BENEFICIARY_RESPONSE_TIMEOUT = "U09";

	public static final String DUPLICATE_TXN = "19";

	public static final String NOREQUESTAVAILABLE = "RM0";

	public static final String REQUEST_ID_VALIDATION_FAILURE = "RM1";
	public static final String ACCOUNT_NUMBER_VALIDATION_FAILURE = "RM2";
	public static final String IFSC_CODE_VALIDATION_FAILURE = "RM3";
	public static final String SOURCE_CHANNEL_ID_VALIDATION_FAILURE = "RM4";
	public static final String MOB_SERVICE_PROVIDER_ID_FAILURE = "RM5";
	public static final String SUB_PROD_TYPE_VALIDATION_FAILURE = "RM6";
	public static final String REMITTER_NAME_VALIDATION_FAILURE = "RM7";
	public static final String REMITTER_TYPE_VALIDATION_FAILURE = "RM9";
	public static final String FALCON_FAILURE = "FR";
	
    public static final String TXN_SUCESS = "00";
    public static final String INVALID_AMOUNT_TXN = "13";
    public static final String INVALID_TXN_AMOUNT = "MR";
    public static final String PERTXN_INVALID_TXN_AMOUNT = "04"; 
    public static final String FIR_NOT_ALLOWED = "MN";
    public static final String ORIGINALTXN_FAILED = "M0";
    public static final String BENE_ACCNT_INFO_ABSENT = "M1";
    public static final String REME_ACCNT_INFO_ABSENT = "M1";
    public static final String AMOUNT_LIMIT_EXCEEDED = "M2";
    public static final String ACCOUNT_BLOCKED = "M3";
    public static final String LIMIT_EXCEEDED_FOR_MEMBER_BANK = "M6";
    public static final String PER_LIMIT_EXCEEDED_FOR_MEMBER_BANK = "04";
    public static final String PPI_TXN_NOT_PERMITTED = "M7";
    public static final String CBS_OFFLINE = "08";
    public static final String TIMEOUT = "91";
    public static final String INVALID_IFSC = "MJ";
    public static final String INVALID_BENE_NBIN = "MJ";
    public static final String INCORRECT_OTP = "M9";
    public static final String BENE_IS_MERCHANT = "ML";
    public static final String BENE_IS_NOT_MERCHANT = "MK";
    public static final String INVALID_NBIN = "86";
    public static final String VELOCITY_TXN_FREQ_EXCEEDED = "65";
    public static final String TXN_NOT_PERMITTED_TO_ACCOUNT = "57";
    public static final String MV_ERROR = "MV"; 
    public static final String MA_ERROR = "MA"; 
    public static final String NO_PAYMENT_REF = "PR";
    public static final String NO_MERCHANT_KEY = "PK";
    public static final String RESPONSE_CHECK_SUM_FAIL = "RF";
    public static final String MERCHANT_NO_RESPONSE = "MF";

}
 