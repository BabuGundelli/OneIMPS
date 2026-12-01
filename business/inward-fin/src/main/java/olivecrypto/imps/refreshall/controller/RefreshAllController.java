package olivecrypto.imps.refreshall.controller;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.data.service.CbsResponseCodeMapService;
import olivecrypto.imps.data.service.PropertyService;
@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class RefreshAllController {
	
	PropertyService propertyService;
	CbsResponseCodeMapService cbsResponseCodeMapService;
	RefreshAllController(@Nullable PropertyService propertyService, @Nullable CbsResponseCodeMapService cbsResponseCodeMapService){
		this.cbsResponseCodeMapService = cbsResponseCodeMapService;
		this.propertyService = propertyService;
	}
	
	@GetMapping("/imps/refreshall/propertyconfig")
	public String refreshAllpropertyconfig() {
		log.debug("/imps/refreshAll api is called to refresh the propertyconfigurations");
		propertyService.refreshAll();
		return "PROPERTYCONFIGSERVICES REFRESHED SUCCESSFULLY :)";
	}
	
	@GetMapping("/imps/refreshall/cbsresponsecodes")
	public String refreshAllcbsrc() {
		log.debug("/imps/refreshAll api is called to refresh the cbsrc's");
		cbsResponseCodeMapService.refreshAll();
		return "CBSRESPONSECODEMAPSERVICE REFRESHED SUCCESSFULLY :)";
	}
}
