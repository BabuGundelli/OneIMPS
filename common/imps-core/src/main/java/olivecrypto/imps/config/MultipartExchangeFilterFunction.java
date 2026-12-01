package olivecrypto.imps.config;

import java.net.URI;
import java.nio.charset.StandardCharsets;

import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ClientHttpRequest;
import org.springframework.http.client.reactive.ClientHttpRequestDecorator;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.client.ClientRequest;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;
import org.springframework.web.reactive.function.client.ExchangeFunction;

import olivecrypto.imps.filter.ResponseSecurityHeaders;
import reactor.core.publisher.Mono;

public class MultipartExchangeFilterFunction implements ExchangeFilterFunction {

	protected static final Logger log = LoggerFactory.getLogger("IMPSXML");	
	public Signer sig;
	private ResponseSecurityHeaders responseSecurityHeaders;

	private BodyInserter<?, ? super ClientHttpRequest> decoratedBodyInserter;
	 
	public MultipartExchangeFilterFunction(BodyInserter<?, ? super ClientHttpRequest> decoratedBodyInserter) {
		this.decoratedBodyInserter = decoratedBodyInserter;
	}
	
	public MultipartExchangeFilterFunction(DigitalSigner signer, boolean securityHeadersEnabled) {
		this.sig= signer;
		this.responseSecurityHeaders = new ResponseSecurityHeaders(securityHeadersEnabled);

	}

	@Override
	public Mono<ClientResponse> filter(ClientRequest request, ExchangeFunction next) {

        if (request.method() == HttpMethod.PUT || request.method() == HttpMethod.POST) {
            ClientRequest newRequest = ClientRequest.from(request)
            		 .headers(headers -> 
            			 responseSecurityHeaders.addHeaders(headers)
                     )
                .body(new DecoratingBodyInserter(request.body(), request.url(),sig))
                .build();

            return next.exchange(newRequest);
        } else {
            return next.exchange(request);
        }
    }
	
	static class DecoratingBodyInserter implements BodyInserter<Object, ClientHttpRequest> {

        private final BodyInserter<?, ? super ClientHttpRequest> original;
        private final URI requestUri;
        private final Signer sign;

        public DecoratingBodyInserter(BodyInserter<?, ? super ClientHttpRequest> original, URI requestUri, Signer sig) {
            this.original = original;
            this.requestUri = requestUri;
            this.sign = sig;
        }

        @Override
        public Mono<Void> insert(ClientHttpRequest outputMessage, Context context) {
				return original.insert(new BufferingDecorator(outputMessage, sign), context);
        }
    }

	private static final class BufferingDecorator extends ClientHttpRequestDecorator {
		
		private Signer sig;
		
		private BufferingDecorator(ClientHttpRequest delegate, Signer sig) {
			super(delegate);
			this.sig = sig;
		}

		@Override
		public Mono<Void> writeWith(Publisher<? extends DataBuffer> body) {
			return DataBufferUtils.join(body).flatMap(buffer -> {
				// Add header logic conditionally
				if (getURI().getPath().contains("/imps")) {
		            getHeaders().setContentType(MediaType.APPLICATION_XML);
		            getHeaders().add("Verify", "application/xml");
		        } else {
		            if (!getHeaders().containsKey(HttpHeaders.CONTENT_TYPE)) {
		                getHeaders().setContentType(MediaType.APPLICATION_JSON); 
		            }
		        }
				
				 byte[] bytes = new byte[buffer.readableByteCount()];
				   buffer.read(bytes);
		            DataBufferUtils.release(buffer);
		            
		            String bodyString = new String(bytes, StandardCharsets.UTF_8);
		            String finalString = sig.signXML(bodyString, true);
		            log.info(">>> SENDING XML BODY TO NPCI :{}", finalString);		          
		           
		            DataBuffer newDataBuffer = new DefaultDataBufferFactory().wrap(finalString.getBytes());
		            getHeaders().setContentLength(newDataBuffer.readableByteCount());
		            return super.writeWith(Mono.just(newDataBuffer));
			});
		}
	}
}