package olivecrypto.imps.util;

import java.io.UnsupportedEncodingException;

public class StringUtils {
	private static final int PAD_LIMIT = 8192;

	public static String leftPad(String str, int size) {
		return leftPad(str, size, ' ');
	}

	/**
	 * left pad with '0'
	 * 
	 * @param s   - original string
	 * @param len - desired len
	 * @return zero padded string
	 * @throws ISOException if string's length greater than len
	 */
	public static String zeropad(String s, int len)  {
		return leftPad(s, len, '0');
	}
	public static String toString(byte[] binary) {
		try {
			return new String(binary, "ISO_8859_1");
		} catch (UnsupportedEncodingException e) {
		}
		return new String(binary);
	}

	public static byte[] toByte(String data) {
		try {
			return data.getBytes("ISO_8859_1");
		} catch (UnsupportedEncodingException e) {
		}
		return data.getBytes();
	}

	public static String padright(String s, int len, char c) {
		// s = s.trim();
		if (s.length() > len)
			return s;
		// throw new ISOException("invalid len " +s.length() + "/" +len);
		StringBuffer d = new StringBuffer(len);
		d.append(s);
		int fill = len - s.length();
		while (fill-- > 0)
			d.append(c);
		return d.toString();
	}
    /*
     * Returns last N digits of a String
     */
	public static String lastN(int n,String string) {
		if(string.length()>n)
		   return string.substring(string.length()-n);
		else
		   return string;
	}
	/*
	 * Return first N digits of a String
	 */
	public static String firstN(int n,String string) {
		if(n<string.length())
		   return string.substring(0,n);
		else
		   return string;
	}
	/*
	 * Return substring after N digits
	 */
	public static String afterN(int n,String string) {
		if(n<string.length())
		   return string.substring(n);
		else
		   return string;
	}
	public static String leftPad(String str, int size, char padChar) {
		if (str == null) {
			return null;
		}
		int pads = size - str.length();
		if (pads <= 0) {
			return str;
		}
		if (pads > 8192) {
			return leftPad(str, size, String.valueOf(padChar));
		}
		return padding(pads, padChar).concat(str);
	}

	public static String leftPad(String str, int size, String padStr) {
		if (str == null) {
			return null;
		}
		if (isBlank(padStr)) {
			padStr = " ";
		}
		int padLen = padStr.length();
		int strLen = str.length();
		int pads = size - strLen;
		if (pads <= 0) {
			return str;
		}
		if ((padLen == 1) && (pads <= PAD_LIMIT)) {
			return leftPad(str, size, padStr.charAt(0));
		}

		if (pads == padLen)
			return padStr.concat(str);
		if (pads < padLen) {
			return padStr.substring(0, pads).concat(str);
		}
		char[] padding = new char[pads];
		char[] padChars = padStr.toCharArray();
		for (int i = 0; i < pads; i++) {
			padding[i] = padChars[(i % padLen)];
		}
		return new String(padding).concat(str);
	}

	private static String padding(int repeat, char padChar) throws IndexOutOfBoundsException {
		if (repeat < 0) {
			throw new IndexOutOfBoundsException("Cannot pad a negative amount: " + repeat);
		}
		char[] buf = new char[repeat];
		for (int i = 0; i < buf.length; i++) {
			buf[i] = padChar;
		}
		return new String(buf);
	}

	public static boolean isBlank(String str) {
		return (str == null) || (str.length() == 0);
	}

	public static boolean isNotBlank(String str) {
		return !isBlank(str);
	}

	/*
	 * Truncate data if it is more than the maxlen
	 */
	public static String trim(String in, int maxlen) {
		if (in.length() <= maxlen) {
			return in;
		} else {
			return in.substring(0, maxlen);
		}
	}
}