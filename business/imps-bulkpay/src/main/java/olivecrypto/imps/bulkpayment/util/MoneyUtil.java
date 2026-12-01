package olivecrypto.imps.bulkpayment.util;

import java.math.BigDecimal;

public class MoneyUtil {
	
	public static BigDecimal HUNDRED = new BigDecimal(100);
	
	public static String toPaisa(String amount) {
		BigDecimal bd = new BigDecimal(amount);
		return bd.movePointRight(2).toPlainString();
	}
	
	public static String bigDecimalToPaisa(BigDecimal amount) {
		return amount.movePointRight(2).toPlainString();
	}
	
	public static String convertPaisasToRs(String paisas) {
		String displayAmount = new BigDecimal(paisas).movePointLeft(2).toPlainString();
		return displayAmount;
	}

	
	public static BigDecimal toBigDecimalFromPaisa(String paisas) {
		BigDecimal amount = new BigDecimal(paisas).divide(HUNDRED);
		return amount.setScale(2);
	}
	
	public static BigDecimal toBigDecimalFromString(String amount) {
		return new BigDecimal(amount);
	}
//	public static void main(String[] args) {
//		System.out.println("Amount :: "+MoneyUtil.convertPaisasToRs(MoneyUtil.toPaisa("100.0")));
//		String r1 ="8346123";
//		System.out.println(r1.substring(4));
//	}
	public static boolean isGreaterThan(BigDecimal limitInPaisa, BigDecimal amountInPaisa) {
		return amountInPaisa.compareTo(limitInPaisa) > 0;
	}
	
	public static boolean isEqualTo(BigDecimal limitInPaisa, BigDecimal amountInPaisa) {
		return amountInPaisa.compareTo(limitInPaisa) == 0;
	}
	
	public static boolean isLessThan(BigDecimal limitInPaisa, BigDecimal amountInPaisa) {
		return amountInPaisa.compareTo(limitInPaisa) < 0;
	
	}
}
