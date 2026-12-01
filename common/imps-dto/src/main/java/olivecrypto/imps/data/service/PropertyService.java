package olivecrypto.imps.data.service;

import olivecrypto.imps.domain.PropertyConfiguration;

public interface PropertyService {

	default PropertyConfiguration find(String source, String propertyname) {
		return null;
	}

	default void refreshAll() {
	}
	default String getValue(String source, String messagekey) {
		return null;
	}

	default PropertyConfiguration findBySourceAndPropertyName(String source, String propertyname) {
		return null;
	}
	
	default PropertyConfiguration updatePropertyConfiguration(PropertyConfiguration propertyConfig) {
		return null;
	}
}
