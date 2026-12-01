package olivecrypto.imps.util;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.UUID;
public class Util {

	public static String getBankTxnid(String bankCode) {
		return getBankCode(bankCode) + UUID.randomUUID().toString().replace("-", "");
	}
	
	public static String getBankMessageId(String bankCode) {
		return getBankCode(bankCode) + UUID.randomUUID().toString().replace("-", "");
	}

	public static String getBankCode(String bankCode) {
		if (!isEmpty(bankCode) && bankCode.length() >= 3)
			return bankCode.substring(0, 3).toUpperCase();
		return "NPC";
	}

	public static boolean isEmpty(String val) {
		return val == null || val.trim().isEmpty();
	}

	
	public static String toPaisa(String amount) {
		BigDecimal bd = new BigDecimal(amount);
		return bd.movePointRight(2).toPlainString();
	}
	
	public static String generateRandomString(int length) {
	      String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
	      String CHAR_UPPER = CHAR_LOWER.toUpperCase();
	      String NUMBER = "0123456789";

	      String DATA_FOR_RANDOM_STRING = CHAR_LOWER + CHAR_UPPER + NUMBER;
	      SecureRandom random = new SecureRandom();

	      if (length < 1) throw new IllegalArgumentException();

	      StringBuilder sb = new StringBuilder(length);
	      
	      for (int i = 0; i < length; i++) {
	          int rndCharAt = random.nextInt(DATA_FOR_RANDOM_STRING.length());
	          char rndChar = DATA_FOR_RANDOM_STRING.charAt(rndCharAt);

	          sb.append(rndChar);
	      }

	      return sb.toString();
	  }

	public static String checkCIFID(String cif) {
			if(cif.length()<13) {
		    int numSpaces = 13 - cif.length();
		    cif = String.format("%-" + (cif.length() + numSpaces) + "s", cif);
			}
			if(cif.length()>13) {
				cif=cif.substring(0, 13);
			}
			return cif;
		}

	public static String maskSensitiveData(String account) {
		// TODO Auto-generated method stub
		return "XXXX"+account.substring(account.length()-4);
	}
	
}
