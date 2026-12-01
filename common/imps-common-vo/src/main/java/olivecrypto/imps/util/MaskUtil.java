
package olivecrypto.imps.util;

public class MaskUtil {
    public static String mask(String input) {
        if (input == null || input.length() <= 4) return "****";
        return "****" + input.substring(input.length() - 4);
    }
}
