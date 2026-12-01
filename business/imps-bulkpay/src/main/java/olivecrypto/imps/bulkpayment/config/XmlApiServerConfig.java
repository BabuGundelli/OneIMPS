package olivecrypto.imps.bulkpayment.config;

import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

import org.apache.http.client.HttpClient;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import olivecrypto.imps.bulkpayment.filters.RequestInterceptor;
import olivecrypto.imps.bulkpayment.npci.connector.ImpsConnector;
import olivecrypto.imps.bulkpayment.signers.DigitalSigner;
import olivecrypto.imps.bulkpayment.signers.Signer;

@Configuration
@EnableConfigurationProperties(XmlSupportProperties.class)
//@ComponentScan(basePackages =  {"olivecrypto.imps.web.npci","olivecrypto.imps.service"})
public class XmlApiServerConfig {

	@Autowired
	XmlSupportProperties props;
	
    @Value("${rest.client.connectionTimeoutMillis}")
    private int restClientConnectionTimeoutMillis=5000;
    
    @Value("${rest.client.readTimeoutMillis}")
    private int restClientReadTimeoutMillis=5000;

    @Value("${rest.client.maxConnectionsPerHost}")
    private int restClientMaxConnectionsPerHost=100;

    @Value("${rest.client.maxTotalConnections}")
    private int restClientMaxTotalConnections=100;

    
    public XmlApiServerConfig(){
    	
    }
    
    @Bean
    ImpsConnector getImpsConnector() {
    	return new ImpsConnector(props.getNpciUrl());
    }
    
    
    @Bean
	public Signer getDigitalSigner() throws Exception {
    	 
    	
		return new DigitalSigner(props.getSigner().getKeyFile(), 
				props.getSigner().getPassword().toCharArray(),
				props.getSigner().getAlias());
	}
    
    @Bean(name="xmlRestTemplate")
    public RestTemplate getRestTemplate() throws Exception {
       RestTemplate template = new RestTemplate(getClientHttpRequestFactory());
       
       List<ClientHttpRequestInterceptor> interceptors = new ArrayList<ClientHttpRequestInterceptor>();
   	   interceptors.add(new RequestInterceptor(getDigitalSigner()));
       template.setInterceptors(interceptors);
       return template;
    }
     
     
    private HttpClient getHttpClient() throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
       SSLContextBuilder builder=new SSLContextBuilder();
       builder.loadTrustMaterial(null, getTrustStrategy());
       HostnameVerifier v=new HostnameVerifier() {
           @Override
           public boolean verify(String hostname, SSLSession session) {
                return true;
           }
       };
       SSLConnectionSocketFactory socketFactory=new SSLConnectionSocketFactory(builder.build(),v);
   
       HttpClient httpClient = HttpClients.custom()
            .setMaxConnPerRoute(restClientMaxConnectionsPerHost)
            .setMaxConnTotal(restClientMaxTotalConnections)
            .setSSLSocketFactory(socketFactory)
            .build();
             return httpClient;
       }
       private TrustStrategy getTrustStrategy(){
         TrustStrategy trustStrategy=new TrustStrategy() {
            public boolean isTrusted(
                    final X509Certificate[] chain, String authType) throws CertificateException {
                 return true;
            }
        };
        return trustStrategy;
    }
 
    private ClientHttpRequestFactory getClientHttpRequestFactory() throws KeyManagementException, NoSuchAlgorithmException, KeyStoreException {
    	HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory(getHttpClient());
	      factory.setConnectTimeout(restClientConnectionTimeoutMillis);
	      factory.setReadTimeout(restClientReadTimeoutMillis);
	      return factory;
 
    }

	
  }  