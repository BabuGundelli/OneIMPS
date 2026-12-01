package olivecrypto.imps.bulkpayment.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class ReqUtil {

	public static String getMcc(String channel) {
		Map<String, String> de18ChannelMap = new HashMap<String, String>();

		de18ChannelMap.put("MOB", "4829");
		de18ChannelMap.put("BRC", "4814");
		de18ChannelMap.put("INET", "4829");
		de18ChannelMap.put("POS", "6010");
		de18ChannelMap.put("ATM", "6011");
		de18ChannelMap.put("MAT", "6012");// Micro ATM need to check
		de18ChannelMap.put("CBRC", "4512");// corporate initiated through Branch .as per spec 3.5
		de18ChannelMap.put("CINET", "4513");// corporate initiated through INET .as per spec 3.5
		de18ChannelMap.put("CB","6010");

		return de18ChannelMap.get(channel);
	}
	
	public static String getTid(String name, String mobile) {
		return StringUtils.firstN(3, name) + StringUtils.lastN(5, mobile);
	}
	
	public static String getMid(String name, String mobile) {
		String mid = name + mobile;
		return mid;
	}
	
	public static String getLoc(String name, String mobile) {

			name = StringUtils.padright(name, 25, ' ');

			if (mobile.length() > 10)
				mobile = mobile.substring(mobile.length()-10);
			
			String loc = name + "MOB" + mobile + "IN";
			
			return loc;
		}
	
	public static String getRrn(String stan) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyDDDHH");
		Date d = new Date();
		String rrn = sdf.format(d);
		return rrn.substring(1) + stan;
	}
	
}
