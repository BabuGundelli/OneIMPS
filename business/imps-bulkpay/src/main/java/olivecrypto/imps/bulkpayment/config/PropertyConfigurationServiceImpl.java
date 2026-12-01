package olivecrypto.imps.bulkpayment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import olivecrypto.imps.bulkpayment.model.SysConfig;
import olivecrypto.imps.bulkpayment.repository.PropertyConfigurationDao;

/**
 * Gets the propertie for the source and the key
 */
@Service
public class PropertyConfigurationServiceImpl implements PropertyConfigurationService{
   
	@Autowired
	PropertyConfigurationDao dao;
	@Transactional("transactionManager")
	public String getProperty(String source,String key) {
		if(key==null){
			return null;
		}
		else{
		    SysConfig property = dao.findByGroupAndPropertyName(source, key);
		    if(property!=null) 
			return property.getPropertyValue();
		    else{
		    	return "";
		    }
		}
	}
}
