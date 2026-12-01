package olivecrypto.imps.filter;

import java.io.IOException;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.config.Signer;

@Slf4j
public class RequestInterceptor implements ClientHttpRequestInterceptor {

	protected static final Logger impsxml = LoggerFactory.getLogger("IMPSXML");
	
	private Signer signer;
	
	private ResponseSecurityHeaders responseSecurityHeaders;

	public RequestInterceptor(Signer signer, boolean secuirtyHeadersEnabled) {
		this.signer = signer;
		this.responseSecurityHeaders = new ResponseSecurityHeaders(secuirtyHeadersEnabled);
	}

	@Override
	public ClientHttpResponse intercept(HttpRequest request, byte[] body, ClientHttpRequestExecution execution)	throws IOException {
		String path = request.getURI().getPath();
		if (Stream.of("/imps/", "/udir/", "/benenamelookup/") .anyMatch(path::contains)) {
			request.getHeaders().remove("Content-Type");
			request.getHeaders().add("Content-Type", "application/xml");
			request.getHeaders().add("Verify", "application/xml");
			request.getHeaders().remove("Accept");
			request.getHeaders().add("Accept", "application/xml");
			request = responseSecurityHeaders.addSecurityHeaders(request);
			body = signer.signXML(new String(body), true).getBytes();
		} else {
			log.info("RequestInterceptor intercept path not contains /imps/,/udir/,/benenamelookup/");

		}
		impsxml.info("Sending request URL :{} body :{}", request.getURI(), new String(body));
		ClientHttpResponse res = execution.execute(request, body);
		return res;
	}
}