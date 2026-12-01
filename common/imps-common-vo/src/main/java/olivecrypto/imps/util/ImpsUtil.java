package olivecrypto.imps.util;

public class ImpsUtil {

	
	public static String getLatencyOf(Long startingtime) {
		
		Long latency=System.currentTimeMillis()-startingtime;
		
		return latency.toString();
	}
}
