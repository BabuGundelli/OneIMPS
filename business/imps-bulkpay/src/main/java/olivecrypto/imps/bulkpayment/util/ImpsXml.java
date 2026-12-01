package olivecrypto.imps.bulkpayment.util;

import com.thoughtworks.xstream.XStream;

public class ImpsXml {

	public static int PRETTY_PRINT_INDENT_FACTOR = 4;

	static XStream xs = new XStream();

	public static <J> String toXml(final J instance) {
		return xs.toXML(instance);
	}
}
