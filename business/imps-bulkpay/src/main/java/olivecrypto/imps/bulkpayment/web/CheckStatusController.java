package olivecrypto.imps.bulkpayment.web;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.config.ImpsPnbServerProperties;
import olivecrypto.imps.bulkpayment.service.CTRequestService;
import olivecrypto.imps.bulkpayment.util.ResponseUtil;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiRequest;
import olivecrypto.imps.bulkpayment.vo.CheckStatusApiResponse;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

@RestController
public class CheckStatusController {
	
	@Autowired
	ImpsPnbServerProperties impsPnbServerProp;
	
	@Autowired
	CTRequestService ctRequestService;
	
	@PostMapping(value = "/bulkcheckstatus", consumes = MediaType.APPLICATION_JSON_VALUE , produces = MediaType.APPLICATION_JSON_VALUE)
	public DeferredResult<CheckStatusApiResponse<ResponseBeneDetailsP2A>> processPayment(@RequestBody CheckStatusApiRequest apiRequest , HttpServletRequest request){
		
		CheckStatusApiResponse<ResponseBeneDetailsP2A> channelResponse = ResponseUtil.sendCheckStatusChannelResponse(apiRequest.getParentRRN(), apiRequest, null);
		
		DeferredResult<CheckStatusApiResponse<ResponseBeneDetailsP2A>> result = new DeferredResult<>(impsPnbServerProp.getChkTxnChannelTimeout(),channelResponse);
		
		ctRequestService.processCS(apiRequest, result);
		
		return result;
		
	}
}
