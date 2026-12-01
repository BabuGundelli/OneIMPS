package olivecrypto.imps.util;

import java.io.StringReader;
import java.io.StringWriter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.google.gson.Gson;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.PropertyException;
import jakarta.xml.bind.Unmarshaller;
import olivecrypto.imps.msg.Ack;

public class Log {
	public static int PRETTY_PRINT_INDENT_FACTOR = 4;
	protected static final Logger impsxml = LoggerFactory.getLogger("IMPSXML");
	public static Gson gson = new Gson();

	/** @deprecated */
	@Deprecated
	public static <J> String toXml(final J instance) {
		return toXmlString(instance);
	}

	public static <J> String toJson(final J instance) {
		return gson.toJson(instance);
	}

	/** @deprecated */
	@Deprecated
	public static <J> String toJaxbXml(final J instance) {
		return gson.toJson(instance);
	}

	public static void toImpsxml(String txnId, Ack ack) {
		if (impsxml.isDebugEnabled()) {
			impsxml.debug("{} Ack {} ", txnId, gson.toJson(ack));
		}

	}

	public static void toImpsxml(Ack ack) {
		if (impsxml.isDebugEnabled()) {
			impsxml.debug(" Ack {} ", gson.toJson(ack));
		}

	}

	public static String toXmlString(Object req) {
		try {
			if (req == null) {
				return "";
			}

			JAXBContext requestContext = JAXBContext.newInstance(new Class[]{req.getClass()});
			Marshaller m = requestContext.createMarshaller();
			m.setProperty("jaxb.formatted.output", Boolean.TRUE);
			StringWriter writer = new StringWriter();
			m.marshal(req, writer);
			return writer.toString();
		} catch (PropertyException var4) {
		} catch (JAXBException var5) {
		}

		return "";
	}
	
	public static <T> T xmlToObject(String xml, Class<T> clazz) throws JAXBException {
	    JAXBContext context = JAXBContext.newInstance(clazz);
	    Unmarshaller unmarshaller = context.createUnmarshaller();
	    return (T) unmarshaller.unmarshal(new StringReader(xml));
	}
}