package olivecrypto.imps.dao.service;

import java.util.List;

import olivecrypto.imps.domain.PropertyConfiguration;

public interface PropertyConfigurationService {
   
	//axis
    default List<PropertyConfiguration> findAllProperties(String source){
    	return null;
    }
    //axis
    default PropertyConfiguration findProperty(String source, String name) {
    	return null;
    }
    //axis
    default void updatePropertyConfiguration(PropertyConfiguration pc) {
    	
    }

    void save(PropertyConfiguration ppConfig);
    //axis
    List<PropertyConfiguration> findAll();

      //ubi
    default PropertyConfiguration findByGroupAndPropertyName(String group, String propertyName) {
    	return null;
    }
}
