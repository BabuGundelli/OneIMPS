
package olivecrypto.imps.bulkpayment.filters;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import olivecrypto.imps.bulkpayment.signers.Signer;

/**
 * @author Bharavi
 */
public class RequestInterceptor implements ClientHttpRequestInterceptor {

	protected static final Logger logger = LoggerFactory.getLogger(RequestInterceptor.class);

	protected static final Logger upixml = LoggerFactory.getLogger("IMPS_XML");

	private Signer signer;

	public RequestInterceptor(Signer signer) {
		this.signer = signer;
	}

	@Override
	public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)
			throws IOException {
		request.getHeaders().remove("Content-Type");
		request.getHeaders().add("Content-Type", "application/xml");
		request.getHeaders().add("Verify", "application/xml");

//		logger.info("Body::" + new String(body));
		body = signer.signXML(new String(body), true).getBytes();// outoing
//		logger.info("Sending request to imps url:{}, body: {}", request.getURI(), new String(body));

//		logger.info("upixml.info Request::"+new String(body));
		
		logger.info("Sending with digital::" + new String(body));
		ClientHttpResponse res = execution.execute(request, body);
		return res;
	}
}