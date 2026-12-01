package olivecrypto.imps.cbs;

import org.jpos.q2.Q2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PreDestroy;

@Configuration
public class Switch {
	
  
  @Value("${deploy.dir}")
   String path;
  Q2 q2;
  @Bean
	public Q2 getQ2() throws Exception{
		q2=new Q2(path);
		q2.start();
		return q2;
	}
  
  
  @PreDestroy
	public void cleanUp() throws Exception {
		if (q2 != null) {
			q2.stop();
			q2.shutdown();
		}

  }
}
