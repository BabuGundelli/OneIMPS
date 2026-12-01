package olivecrypto.imps.filter;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;

public class ResponseSecurityHeaders {
	
	 private final boolean enabled;

	    public ResponseSecurityHeaders(boolean enabled) {
	        this.enabled = enabled;
	    }
	
	public HttpRequest addSecurityHeaders(HttpRequest request) {
		if(!enabled) {
			return request;
		}

	    // Prevent MIME sniffing
	    request.getHeaders().add("X-Content-Type-Options", "nosniff");

	    // Prevent clickjacking
	    request.getHeaders().add("X-Frame-Options", "DENY");

	    // Legacy XSS protection (for compliance)
	    request.getHeaders().add("X-XSS-Protection", "1; mode=block");

	    // Enforce HTTPS for 1 year
	    request.getHeaders().add("Strict-Transport-Security",
	            "max-age=31536000; includeSubDomains");

	    // Strong Content Security Policy (API safe version)
	    request.getHeaders().add("Content-Security-Policy",
	            "default-src 'none'; " +
	            "script-src 'self'; " +
	            "connect-src 'self'; " +
	            "img-src 'self'; " +
	            "style-src 'self'; " +
	            "base-uri 'self'; " +
	            "form-action 'self'; " +
	            "frame-ancestors 'none';");
	    
	    return request;
	}

	public HttpHeaders addHeaders(HttpHeaders headers) {
		if(!enabled) {
			return null;
		}
		 headers.add("X-Content-Type-Options", "nosniff");
         headers.add("X-Frame-Options", "DENY");
         headers.add("X-XSS-Protection", "1; mode=block");
         headers.add("Strict-Transport-Security",
                 "max-age=31536000; includeSubDomains");

         headers.add("Content-Security-Policy",
                 "default-src 'none'; " +
                 "script-src 'self'; " +
                 "connect-src 'self'; " +
                 "img-src 'self'; " +
                 "style-src 'self'; " +
                 "base-uri 'self'; " +
                 "form-action 'self'; " +
                 "frame-ancestors 'none';");
		return headers;
		
	}
	

}
