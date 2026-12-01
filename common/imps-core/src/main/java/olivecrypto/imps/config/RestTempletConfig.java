package olivecrypto.imps.config;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;

import org.apache.hc.client5.http.ConnectionKeepAliveStrategy;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.socket.ConnectionSocketFactory;
import org.apache.hc.client5.http.socket.PlainConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.TrustSelfSignedStrategy;
import org.apache.hc.core5.http.HeaderElement;
import org.apache.hc.core5.http.HeaderElements;
import org.apache.hc.core5.http.HttpResponse;
import org.apache.hc.core5.http.config.Registry;
import org.apache.hc.core5.http.config.RegistryBuilder;
import org.apache.hc.core5.http.message.BasicHeaderElementIterator;
import org.apache.hc.core5.http.protocol.HttpContext;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.apache.hc.core5.ssl.SSLContexts;
import org.apache.hc.core5.util.Args;
import org.apache.hc.core5.util.TimeValue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import com.google.gson.Gson;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.filter.RequestInterceptor;

@Configuration
@Slf4j
public class RestTempletConfig {


	@Value("${enable.proxy.npci:false}")
	boolean enableProxy;

	@Value("${proxy.npci.ip}")
	public String ip;

	@Value("${proxy.npci.port}")
	public int port;

	@Value("${bank.digital.file}")
	private String keyPemPath;

	@Value("${bank.signer.file}")
	private String certPemPath;

	@Value("${rest.connect_timeout:30000}")
	private int CONNECT_TIMEOUT;

	// The timeout when requesting a connection from the connection manager.
	@Value("${rest.request_timeout:30000}")
	private int REQUEST_TIMEOUT;
	@Value("${rest.default_keep_alive_time_millis:20000}")
	private int DEFAULT_KEEP_ALIVE_TIME_MILLIS;
	@Value("${rest.close_idle_connection_wait_time_secs:30}")
	private int CLOSE_IDLE_CONNECTION_WAIT_TIME_SECS;

	@Value("${rest.client.connectionTimeoutMillis:5000}")
	private int restClientConnectionTimeoutMillis ;

	@Value("${rest.client.readTimeoutMillis:5000}")
	private int restClientReadTimeoutMillis ;

	@Value("${rest.client.maxConnectionsPerHost:100}")
	private int restClientMaxConnectionsPerHost;

	@Value("${rest.client.maxTotalConnections:100}")
	private int restClientMaxTotalConnections;

	@Value("${host.name:}")
	public String host;
	
	@Value("${security.outbound.headers.enabled:true}")
	public boolean securityHeadersEnabled;

	private Set<String> allowedHostNames;

	@PostConstruct
	public void init() {
		this.allowedHostNames = Stream.of(host.split(",")).collect(Collectors.toSet());
	}

	public RestTempletConfig() {
	}

	@Bean
	public Signer getDigitalSigner() throws Exception {

		return new DigitalSigner(keyPemPath, certPemPath);
	}

	@Bean(name = "xmlRestTemplate")
	public RestTemplate getRestTemplate() throws Exception {
		RestTemplate template = new RestTemplate(clientHttpRequestFactoryWithoutProxy());
		List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();
		interceptors.add(new RequestInterceptor(getDigitalSigner(), securityHeadersEnabled));
		template.setInterceptors(interceptors);
		return template;
	}

	@Bean
	public PoolingHttpClientConnectionManager poolingConnectionManager() {
		try {
			SSLContext sslContext = SSLContexts.custom()
				    .loadTrustMaterial(null, (certs, authType) -> true)
				    .build();
			SSLConnectionSocketFactory sslsf = new SSLConnectionSocketFactory(sslContext, NoopHostnameVerifier.INSTANCE);
			//sslsf = getSSLConnectionSocketFactory(); // new SSLConnectionSocketFactory(builder.build(), v);
			
			
			
			
			Registry<ConnectionSocketFactory> socketFactoryRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
					.register("https", sslsf).register("http", new PlainConnectionSocketFactory()).build();

			PoolingHttpClientConnectionManager poolingConnectionManager = new PoolingHttpClientConnectionManager(
					socketFactoryRegistry);
			poolingConnectionManager.setMaxTotal(restClientMaxTotalConnections);
			poolingConnectionManager.setDefaultMaxPerRoute(restClientMaxTotalConnections);
			ConnectionConfig connConfig = ConnectionConfig.custom()
					.setConnectTimeout(restClientConnectionTimeoutMillis, TimeUnit.SECONDS)
					.setSocketTimeout(restClientReadTimeoutMillis, TimeUnit.SECONDS).build();
			poolingConnectionManager.setDefaultConnectionConfig(connConfig);
			return poolingConnectionManager;
		} catch (Exception e) {
			log.error("Pooling Connection Manager Initialisation failure because of " + e.getMessage(), e);
		}
		return null;
	}

	private SSLConnectionSocketFactory getSSLConnectionSocketFactory() {
		try {
			SSLContextBuilder builder = new SSLContextBuilder().setProtocol("TLSv1.2");
			builder.loadTrustMaterial(null, new TrustSelfSignedStrategy());
			return new SSLConnectionSocketFactory(builder.build(), getHostnameVerifier());
		} catch (Exception e) {
			log.error("Error creating SSLConnectionSocketFactory: " + e.getMessage(), e);
			return null;
		}
	}

	private HostnameVerifier getHostnameVerifier() {
		return (hostname, session) -> {
			log.info("Verifying hostname: {}", hostname);
			if (allowedHostNames.contains(hostname)) {
				return true;
			}
			log.warn("Hostname verification failed for hostname: {}", hostname);
			return false;
		};
	}

	@Bean
	public ConnectionKeepAliveStrategy connectionKeepAliveStrategy() {
		return new ConnectionKeepAliveStrategy() {
			@Override
			public TimeValue getKeepAliveDuration(HttpResponse response, HttpContext context) {
				Args.notNull(response, "HTTP response");
				try {
					BasicHeaderElementIterator it = new BasicHeaderElementIterator(
							response.headerIterator(HeaderElements.KEEP_ALIVE));
					while (it.hasNext()) {
						HeaderElement he = it.next();
						String param = he.getName();
						String value = he.getValue();

						if (value != null && param.equalsIgnoreCase("timeout")) {
							return TimeValue.ofSeconds(Long.parseLong(value) * 1000);
						}
					}
				} catch (Exception e) {
					log.error("ConnectionKeepAliveStrategy error {}", e.getMessage());
				}
				return TimeValue.ofSeconds(DEFAULT_KEEP_ALIVE_TIME_MILLIS);
			}
		};
	}

	@Bean
	public CloseableHttpClient httpClientWithoutProxy() {
		RequestConfig requestConfig = RequestConfig.custom()
				.setConnectionRequestTimeout(restClientConnectionTimeoutMillis, TimeUnit.MILLISECONDS)
				.setResponseTimeout(restClientReadTimeoutMillis, TimeUnit.MILLISECONDS).build();

		return HttpClients.custom().setConnectionManager(poolingConnectionManager())
				.setDefaultRequestConfig(requestConfig).setKeepAliveStrategy(connectionKeepAliveStrategy()).build();
	}

	@Bean
	public Runnable idleConnectionMonitor(final PoolingHttpClientConnectionManager connectionManager) {
		return new Runnable() {
			@Override
			public void run() {
				try {
					if (connectionManager != null) {
						log.debug("run IdleConnectionMonitor - Closing expired and idle connections..."
								+ connectionManager.getMaxTotal() + ", avail:"
								+ new Gson().toJson(connectionManager.getTotalStats()));
						connectionManager.closeExpired();
						connectionManager
								.closeIdle(TimeValue.of(CLOSE_IDLE_CONNECTION_WAIT_TIME_SECS, TimeUnit.SECONDS));
					} else {
						log.debug("run IdleConnectionMonitor - Http Client Connection manager is not initialised");
					}
				} catch (Exception e) {
					log.error("run IdleConnectionMonitor - Exception occurred. msg={}, e={}", e.getMessage(), e);
				}
			}
		};
	}

	@Bean
	public HttpComponentsClientHttpRequestFactory clientHttpRequestFactoryWithoutProxy() {
		HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory();
		clientHttpRequestFactory.setHttpClient(httpClientWithoutProxy());
		return clientHttpRequestFactory;
	}

}