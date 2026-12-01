package olivecrypto.imps.bulkpayment.exception;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
/*
 * Internal Response codes and may be same as NPCI code as much as possible
 * HowEver We can define a complete new codes and do a mapping with NPCI using Transalation
 * Ex:   KNF - KeyNotFound for a merchant transaction can be translated to MV
 */
public enum IMPSResponseCode {
	
  TXN_SUCESS("00","Successful Transaction"),
  CBS_TXN_SUCESS("000","Successful Transaction"),
  INVALID_AMOUNT("13","Invalid Amount"),
  
  INVALID_BENE_DETAILS("IB", "Invalid Beneficiary Details"),
  
  SUCCESS("00","SUCCESS"),
  
  FAILURE("01","Failure"),
  
  MISSING_PERAMETERS("MP", "Missing Perameters"),
  
  ORIGINALTXN_FAILED("M0","Original credit transaction failed"),
  BENE_ACCNT_INFO_ABSENT("M1","Invalid Beneficiary Mobile Number/MMID"),
  REME_ACCNT_INFO_ABSENT("M1","Invalid Remittor Mobile Number/MMID"),
  AMOUNT_LIMIT_EXCEEDED("M2","Amount limit Exceeded"),
  ACCOUNT_BLOCKED("M3","Account blocked/Frozen"),
  NRE_ACCOUNT("M4","NRE Account"),
  ACCOUNT_CLOSED("M5","Account Closed"),
  LIMIT_EXCEEDED_FOR_MEMBER_BANK("M6","Limit exceeded for member bank"),
  INVALID_PIN("M7","Invalid Pin"),
  PPI_TXN_NOT_PERMITTED("M7","Transaction Not Permitted"),
  CBS_OFFLINE("08","CBS Offline"),
  //NODE_OFFLINE("91","CBS Offline"),
  TIMEOUT("91","Time out"),
  DEEMED("91","Deemed"),
  DEEMED_TXN("91","Transaction Time Out"),
  INVALID_IFSC("92","Invalid IFSC"),
  SYSTEM_MALFUNCTION("96","Unable to process"),
  INVALID_OTP("M8","Invalid OTP"),//When to use
  INCORRECT_OTP("M9","Incorrect OTP"),
  OTP_LIMIT_EXCEEDED("MH", "OTP TRANSACTION LIMIT EXCEEDED"),
  BENE_IS_MERCHANT("ML","P2P Not allowed for merchat, use P2M"),
  BENE_IS_NOT_MERCHANT("MK","P2M Not allowed for customer, use P2P"),
  
  EXPIRED_OTP("MZ"," OTP Expired"),
  INVALID_NBIN("86","Invalid NBIN"),
  INVALID_TRANSACTION("12","Invalid Transaction"),
  NOT_SUFFICIENT_FUNDS("51","Not sufficient funds"),
  CUT_OFF_IN_PROGRESS("90","Cutoff is in progress"),
  VELOCITY_TXN_FREQ_EXCEEDED("65","Txn frequency exceeded"),
  DUPLICATE_TRANSACTION("94","Duplicate Transaction"),
  TXN_NOT_PERMITTED_TO_ACCOUNT("57","Transaction not permitted to account"),

  ACK_FAILURE("NE","NACK Error"),
  
  MV_ERROR("MV","Merchant Online Validation Required Not Available"),
  MA_ERROR("MA","Merchant Validation Fail"),
  NO_PAYMENT_REF("PR","Payment Reference value is required. But value not present"),
  NO_MERCHANT_Key("PK","Merchant key Not configured"),
  RESPONSE_CHECK_SUM_FAIL("RF","Online Merchant validation Response Check Sum Value Not Correct"),
  MERCHANT_NO_RESPONSE("MF","No response from merchant to the verification request of acquiring bank of merchant"),
  DUPLICATE_OUTWARD_TRANSACTION("19","Duplicate Transaction"),
  ;//Not merchant
	  private static final Map<String,IMPSResponseCode> lookup  = new HashMap<String,IMPSResponseCode>();
	  
	     static {
	          for(IMPSResponseCode s : EnumSet.allOf(IMPSResponseCode.class)){
	               lookup.put(s.getCode(), s);
	              // log.info("<property name=\"9039 9000190001\" value=\""+s.name()+"\/">  <!-- "+ s.getCode()+" -->");
	          }
	     }

	     private String code;
	     private String desc;
	     

	     public String getDesc() {
			return desc;
		}

		private IMPSResponseCode(String code,String desc) {
	          this.code = code;
	          this.setDesc(desc);
	     }

	     public String getCode() { return code; }

	     
	     public static IMPSResponseCode get(String code) {
	    	 
	    	 IMPSResponseCode status=lookup.get(code); 
	          return status;
	     }

		//public String getDesc() {
		//	return desc;
		//}

		public void setDesc(String desc) {
			this.desc = desc;
		}
		public static void main(String args[]){
	
//	 	log.info(IMPSResponseCode.get("M7"));
		}
}
