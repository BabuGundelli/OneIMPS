package olivecrypto.imps.config;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ExchangeFilterFunction;

import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Component
@Slf4j
public class RequestInterceptor {

    public ExchangeFilterFunction requestLoggingFilter() {
        return ExchangeFilterFunction.ofRequestProcessor(request -> {
            log.info("[WebClient Interceptor] Sending request to URI: " + request.url());
            return Mono.just(request);
        });
    }

    public ExchangeFilterFunction responseLoggingFilter() {
        return ExchangeFilterFunction.ofResponseProcessor(response -> {
            log.info("[WebClient Interceptor] Received response: " + response.statusCode());
            return Mono.just(response);
        });
    }
}
