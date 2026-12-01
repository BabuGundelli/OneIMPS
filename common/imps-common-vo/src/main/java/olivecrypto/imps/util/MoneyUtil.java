package olivecrypto.imps.util;

import java.math.BigDecimal;
public class MoneyUtil {
  
  public static String convertPaisasToRs(String paisas) {
    String displayAmount = (new BigDecimal(paisas)).movePointLeft(2).toPlainString();
    return displayAmount;
  }
  
  public static String formatAmount(String in) {
    return convertPaisasToRs(toPaisa(in));
  }

  public static String toPaisa(String amount) {
	  BigDecimal bd = new BigDecimal(amount);
	  return bd.movePointRight(2).toPlainString();
  }
}
