package olivecrypto.imps.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;
import olivecrypto.imps.schedular.SchedularService;

@RestController
@RequestMapping("/mSwitch")
@Slf4j
public class AccountProvidersController {
	@Autowired
	SchedularService schedularService;
	/*
	 * this is the manual api for triggering list account providers data
	 *  and switch is using same request preparation method that was used in scheduler
	 *  
	 *  
	 * */
	@PostMapping("/imps/accountproviders")
	public String listAccountProviders() {
		try {
			schedularService.reqListAccPvd();
			return "Manual Request is intiated to get ListAccount Providers data";
		} catch (Exception e) {
			log.error("Exception while intiating request to get ListAccount Providers data");
			 return "Techinal error";
		}
	}
	
}
