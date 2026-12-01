package olivecrypto.imps.config;

import org.apache.catalina.connector.Connector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.extern.slf4j.Slf4j;

@Configuration
@Slf4j
public class EnableHttpPort {

	@Value("${server.http.port}")
    String port;
	@Bean(name = "httpport")
	public WebServerFactoryCustomizer<TomcatServletWebServerFactory> servletContainerCustomizer() {
		return factory -> {
			log.debug("Enabled http port with server.port:{}", port);
			Connector httpConnector = new Connector("org.apache.coyote.http11.Http11NioProtocol");
			httpConnector.setScheme("http");
			httpConnector.setPort(Integer.valueOf(port)); 
			httpConnector.setSecure(false);
			factory.addAdditionalTomcatConnectors(httpConnector);
			log.debug("done http port with server.port:{}", port);

		};
	}
}
