package olivecrypto.imps.config;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.cert.CertificateException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.GenericFilterBean;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import olivecrypto.imps.filter.RequestWrapper;

//@Component
//@Order(1)
//@Lazy
public class ImpsAuthFilter extends GenericFilterBean implements HandlerInterceptor {
	

	protected static final Logger logger = LoggerFactory.getLogger(ImpsAuthFilter.class);
	protected static final Logger impsxml = LoggerFactory.getLogger("IMPSXML");

	String path;
	boolean skipSign;
	VerifySignature verify = null;

	public ImpsAuthFilter(String path, String skipSign) throws CertificateException, FileNotFoundException, IOException  {
		this.path = path;
		this.skipSign = (StringUtils.hasLength(skipSign) && ("Y".equalsIgnoreCase(skipSign) || "true".equalsIgnoreCase(skipSign)));
		this.verify = new VerifySignature(path);
	}


	
	@Override
	public void doFilter(ServletRequest req, ServletResponse res, final FilterChain filterChain)
			throws ServletException, IOException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletResponse response = (HttpServletResponse) res;
		RequestWrapper requestWrapper = new RequestWrapper(request);

	    logger.debug("In IMPSAuthFilter::{} from {}", request.getRequestURI(), request.getRemoteAddr());
	    if (request.getRequestURI().startsWith("/imps") || request.getRequestURI().startsWith("/udir") || request.getRequestURI().startsWith("/benenamelookup")) {
			try {
				String requestUri = request.getRequestURI();
				if (!"/imps/test".equals(requestUri)) {
				    impsxml.info("URL {}, data {}", requestUri, requestWrapper.getPayload());
				}
				if (skipSign || verify.isXmlDigitalSignatureValid(requestWrapper.getPayload()) ) {
					filterChain.doFilter(requestWrapper, response);
				} else {
					logger.error("Signature Matching failed.." + request.getRequestURI());
					filterChain.doFilter(requestWrapper, response);
				}
			} catch (Exception e) {
				logger.error("Error in Auth filter..", e);
			}
		} else {// other path
			logger.debug("URL {}, data {}", request.getRequestURI(), requestWrapper.getPayload());
			filterChain.doFilter(requestWrapper, response);
		}
	 }
	
}