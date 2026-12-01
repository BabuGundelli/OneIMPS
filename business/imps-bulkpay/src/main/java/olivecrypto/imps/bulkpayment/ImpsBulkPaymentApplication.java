package olivecrypto.imps.bulkpayment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.ComponentScan;

import olivecrypto.imps.bulkpayment.config.EnableSwitch;

@SpringBootApplication
@EnableSwitch
@ComponentScan(basePackages = {"olivecrypto.imps.bulkpayment"})
public class ImpsBulkPaymentApplication extends SpringBootServletInitializer {
 
	public static void main(String[] args) {
		SpringApplication.run(ImpsBulkPaymentApplication.class, args);
	}

}
