package olivecrypto.imps.util;

import java.io.StringWriter;

import com.google.gson.Gson;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;

public class PayeeLog {

	static Gson json = new Gson();

	public static <J> String toXml(final J instance) {
		try {
			JAXBContext context = JAXBContext.newInstance(instance.getClass());
			Marshaller marshaller = context.createMarshaller();
			marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
			StringWriter writer = new StringWriter();
			marshaller.marshal(instance, writer);
			return writer.toString();
		} catch (Exception e) {
			throw new RuntimeException("XML conversion failed", e);
		}
	}

	public static <J> String toJson(final J instance) {
		return json.toJson(instance);
	}
}
