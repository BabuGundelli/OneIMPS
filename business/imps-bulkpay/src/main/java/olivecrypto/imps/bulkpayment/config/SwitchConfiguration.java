package olivecrypto.imps.bulkpayment.config;  
 
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
 
@Configuration
public class SwitchConfiguration
{
	
	@Value("${deploy:./deploybulk}")
	String deployFolderName;
	
	Logger logger=LoggerFactory.getLogger(SwitchConfiguration.class);
    /*@Autowired
    ApplicationContext ctx;*/
    
    @ConditionalOnMissingBean(Switch.class)
    @Bean(initMethod = "start", destroyMethod = "stop")
    public Switch q2Service( )
    {
    	System.out.println("Deploy name :: " + deployFolderName);
        return new Switch(deployFolderName);
    }
}