package olivecrypto.imps.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.cache.service.PropertyServiceData;
import olivecrypto.imps.cache.service.ServiceProviderData;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class ImpsCacheController {

	@Autowired(required = false)
	PropertyServiceData propertyServiceData;
	@Autowired(required = false)
	ServiceProviderData providerData;

	@GetMapping("/properties")
	public List<Object> getproperties() {
		log.info("/properties landed");
		return propertyServiceData.getAll();
	}

	@GetMapping("/property")
	public String getPropertieBySourceName(@RequestParam(name = "source") String source,
			@RequestParam(name = "propertyName") String propertyName) {
		return propertyServiceData.getDetails(source, propertyName);
	}

	@GetMapping("/service-providers")
	public List<Object> getServiceProviders() {
		return providerData.getAllServiceProvoders();
	}
	
	//For UBI
	@GetMapping("/serviceproviders/{mspId}")
	public List<Object> findServiceProvider(@PathVariable(name = "mspId") String mspId) {
		return providerData.findServiceProvider(mspId);
	}
	
	//For Axis
	@GetMapping("/service-provider/{mspId}")
	public Object getServiceProvider(@PathVariable(name = "mspId") String mspId) {
		return providerData.getServiceProvider(mspId);
	}
}