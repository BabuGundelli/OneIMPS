package olivecrypto.imps.util;

import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import olivecrypto.imps.msg.AccountDetailType;
import olivecrypto.imps.msg.AccountType.Detail;
import olivecrypto.imps.msg.DeviceTagNameType;
import olivecrypto.imps.msg.DeviceType.Tag;

public class IssuerUtils {

	public static String getDevice(List<Tag> tag, DeviceTagNameType name) {

		Map<DeviceTagNameType, String> deviceDetailsMap = tag.stream()
				.filter(t -> t.getName() != null && t.getValue() != null)
				.collect(Collectors.toMap(Tag::getName, Tag::getValue));
		if (deviceDetailsMap.containsKey(name))
			return deviceDetailsMap.get(name);
		return null;
	}

	public static String getPayee(List<Detail> details, AccountDetailType name) {
		Map<AccountDetailType, String> payeeAccDetailMap = details.stream().filter(c -> c.getName() != null)
				.collect(Collectors.toMap(Detail::getName, Detail::getValue));
		if (payeeAccDetailMap.containsKey(name))
			return payeeAccDetailMap.get(name);
		return null;
	}

	public static String getPayer(List<Detail> details, AccountDetailType name) {
		Map<AccountDetailType, String> payeeAccDetailMap = details.stream().filter(c -> c.getName() != null)
				.collect(Collectors.toMap(Detail::getName, Detail::getValue));
		if (payeeAccDetailMap.containsKey(name))
			return payeeAccDetailMap.get(name);
		return null;
	}

	public static String getAccountDetails(List<Detail> details, AccountDetailType accountDetailType) {
		for (Detail detail : details) {
			if (detail.getName().equals(accountDetailType)) {
				return detail.getValue();
			}
		}
		return null;
	}

	public static String cbsResponseCode(String code) {
		if (code.equals("000"))
			return "00"; // 000 00
		else if (code.equals("114"))
			return "52"; // 114 M5
		else if (code.equals("115"))
			return "12"; // 115 12
		else if (code.equals("116"))
			return "51"; // 116 51
		else if (code.equals("119"))
			return "M3"; // 119 57 / M3
		else if (code.equals("121"))
			return "M2"; // 121 61 / M2
		else if (code.equals("180"))
			return "M2"; // 180 61 / M2
		else if (code.equals("184"))
			return "M5";
		else if (code.equals("185"))
			return "13"; // 185 13
		else if (code.equals("800"))
			return "21"; // 800 21
		else if (code.equals("902"))
			return "12"; // 902 12
		else if (code.equals("904"))
			return "30"; // 904 30
		else if (code.equals("906"))
			return "91"; // 906 96
		else if (code.equals("907"))
			return "91"; // 907 91
		else if (code.equals("909"))
			return "91"; // 909 96
		else if (code.equals("911"))
			return "91"; // 911 91
		else if (code.equals("913"))
			return "00"; // 913 00
		else if (code.equals("333"))
			return "M1";
		else if (code.equals("331"))
			return "91";
		if (code.equals("332"))
			return "54";
		else if (code.equals("334"))
			return "41";
		else if (code.equals("335"))
			return "14";

		return "91";
	}

	public static String generateRandomString(int length) {
		String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
		String CHAR_UPPER = CHAR_LOWER.toUpperCase();
		String NUMBER = "0123456789";
		String DATA_FOR_RANDOM_STRING = CHAR_LOWER + CHAR_UPPER + NUMBER;
		SecureRandom random = new SecureRandom();
		if (length < 1)
			throw new IllegalArgumentException();
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			int rndCharAt = random.nextInt(DATA_FOR_RANDOM_STRING.length());
			char rndChar = DATA_FOR_RANDOM_STRING.charAt(rndCharAt);
			sb.append(rndChar);
		}
		return sb.toString();
	}

	public static String getStatus(String rc) {
		if (rc.equals("00"))
			return "SUCCESS";
		else if (rc.equals("91"))
			return "DEEMED";
		else
			return "FAILURE";
	}
}
