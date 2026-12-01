package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import olivecrypto.imps.service.SewaValidationService;

@RestController
@RequestMapping("/mSwitch")
public class SewaController {

	private Logger log = LoggerFactory.getLogger(this.getClass());

	SewaValidationService validateService;

	public SewaController(@Nullable SewaValidationService validateService) {
		this.validateService = validateService;
	}

	/**
	 * added parameter specification due to ambiguous
	 * 
	 * auth api for  checking impsswitch status
	 * 
	 * @param username
	 * @param password
	 * @return
	 */

	@RequestMapping(value = "/home", method = RequestMethod.GET, params = {"username", "password"})
	public @ResponseBody String home(@RequestParam("username") String username, @RequestParam("password") String password) {
		log.info("/home request username :{} and password :{}", username, password);
		return validateService.processSewa(username, password);
	}
	
	
	/**
	 * w.o params plain api for checking impsswitch status
	 * @return
	 */
	@RequestMapping(value="/home", method=RequestMethod.GET, params = {"!username", "!password"})
	public String homeWithoutParams(){
	    return "IMPS SWITCH";
	}
}
