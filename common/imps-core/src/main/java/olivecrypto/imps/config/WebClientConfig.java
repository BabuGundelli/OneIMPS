package olivecrypto.imps.config;
import java.time.Duration;

import javax.net.ssl.SSLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.http.codec.xml.Jaxb2XmlDecoder;
import org.springframework.http.codec.xml.Jaxb2XmlEncoder;
import org.springframework.web.reactive.function.client.WebClient;

import io.netty.channel.ChannelOption;
import io.netty.handler.ssl.SslContext;
import io.netty.handler.ssl.SslContextBuilder;
import io.netty.handler.ssl.util.InsecureTrustManagerFactory;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;
import reactor.netty.resources.LoopResources;



@Configuration
@Slf4j
public class WebClientConfig {

	@Value("${bank.digital.file}")
	private String keyPemPath;

	@Value("${bank.signer.file}")
	private String certPemPath;

    @Value("${web.client.connectionTimeoutMillis:5000}")
    private int webClientConnectionTimeoutMillis;//
    
    @Value("${web.client.readTimeoutMillis:5000}")
    private int webClientReadTimeoutMillis;

    @Value("${web.client.maxConnectionsPerHost:100}")
    private int webClientMaxConnectionsPerHost;

    @Value("${web.client.maxTotalConnections:100}")
    private int webClientMaxTotalConnections;
    
    @Value("${security.outbound.headers.enabled:true}")
	public boolean securityHeadersEnabled;
	
	DigitalSigner signer;
	MultipartExchangeFilterFunction filterFunction;
	
	@PostConstruct
	public void init() {
		log.info("WebClientConfig.init()");
		if(signer == null) {
			log.info("WebClientConfig keyStoreFile: "+keyPemPath+", keyStorePassword: "+certPemPath);
			signer = new DigitalSigner(keyPemPath, certPemPath);
		}
		filterFunction = new MultipartExchangeFilterFunction(signer, securityHeadersEnabled);
	}
	
	
    @Bean
    @Primary
    public WebClient mySignedWebClient() throws SSLException{
    	log.info("created bean webClint");
        return WebClient.builder()
                .filter(filterFunction)
                .clientConnector(new ReactorClientHttpConnector(createHttpClient()))
                .codecs(configurer -> {
                    configurer.defaultCodecs().jaxb2Encoder(new Jaxb2XmlEncoder());
                    configurer.defaultCodecs().jaxb2Decoder(new Jaxb2XmlDecoder());
                })
                .build();
    }
    
    private SslContext createNettySslContext() throws SSLException {
		return SslContextBuilder
				.forClient()
				.trustManager(InsecureTrustManagerFactory.INSTANCE)
				.protocols("TLSv1.2","TLSv1.3")
				.build();
	}

	private ConnectionProvider createConnectionProvider() {
		return ConnectionProvider
				.builder("webclient-conn-pool")
				.maxConnections(webClientMaxTotalConnections)
				.maxIdleTime(Duration.ofMillis(webClientConnectionTimeoutMillis))
				.maxLifeTime(Duration.ofMillis(30000))
				.pendingAcquireTimeout(Duration.ofMillis(60000))
				.build();
	}

	private HttpClient createHttpClient() throws SSLException {
		return HttpClient.create(createConnectionProvider())
				.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, webClientConnectionTimeoutMillis)
				.doOnConnected(connection -> {
					connection.addHandlerLast(new ReadTimeoutHandler(webClientReadTimeoutMillis));
					connection.addHandlerLast(new WriteTimeoutHandler(webClientReadTimeoutMillis));
				}).secure(sslContextSpec -> {
					try {
						sslContextSpec.sslContext(createNettySslContext());
					} catch (SSLException e) {
						e.printStackTrace();
					}
				})

				.runOn(LoopResources.create("webclient-loop", 8, true));
	}
}
