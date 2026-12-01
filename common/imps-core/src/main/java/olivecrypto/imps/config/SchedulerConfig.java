package olivecrypto.imps.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import jakarta.annotation.PostConstruct;
import olivecrypto.imps.schedular.SchedularService;

@Configuration
@EnableScheduling
public class SchedulerConfig {

	Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	SchedularService service;
	@Autowired
	Environment env;
	

	@PostConstruct
	private void init() {
		log.info("SchedulerConfig.init()");
	}

	@Scheduled(fixedRate = 3 * 60 * 1000)
	public void sendHrtBeat() {
		if (Boolean.parseBoolean(env.getProperty("hbt.cron.enabled", "true"))) {
        service.reqHtbtoNPCI();
		}
	}
	
	/**Scheduled cron job will run on daily basis using this property->scheduler.accpvd.cron=0 0 2 * * *
	 * 
	 */ 
	@Scheduled(cron = "${scheduler.accpvd.cron}")
	public void processDailyTasks() {
		if (Boolean.parseBoolean(env.getProperty("listAccPvd.cron.enabled", "true"))) {
	        service.reqListAccPvd();
			}
		}

}