package olivecrypto.imps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.PropertySource;
import org.springframework.scheduling.annotation.EnableAsync;

import olivecrypto.imps.config.ImpsProperties;

@SpringBootApplication
@PropertySource("classpath:application.properties")
@EnableAsync
@EnableConfigurationProperties(ImpsProperties.class)
public class ImpsApplication {

  public static void main(String[] args) {
    SpringApplication.run(ImpsApplication.class, args);
  }

}