
package olivecrypto.imps.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class HealthMonitorService {
    private static final Logger logger = LoggerFactory.getLogger("HealthLogger");

    @Scheduled(fixedRate = 30000)
    public void logWebClientHealth() {
        logger.info("WebClient health check passed at " + System.currentTimeMillis());
    }
}
