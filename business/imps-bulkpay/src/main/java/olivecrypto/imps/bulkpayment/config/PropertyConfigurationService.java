package olivecrypto.imps.bulkpayment.config;

import org.springframework.stereotype.Service;

/**
 * Gets the propertie for the source and the key
 */
@Service 
public interface PropertyConfigurationService {

	public String getProperty(String source,String key); 
}
