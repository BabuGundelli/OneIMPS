package olivecrypto.imps.bulkpayment.web;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.async.DeferredResult;

import olivecrypto.imps.bulkpayment.service.BulkRequestProcessService;
import olivecrypto.imps.bulkpayment.util.ResponseUtil;
import olivecrypto.imps.bulkpayment.vo.PaymentRequest;
import olivecrypto.imps.bulkpayment.vo.PaymentResponse;
import olivecrypto.imps.bulkpayment.vo.ResponseBeneDetailsP2A;

@RestController
public class BulkPaymentController {
	
	@Value("${channel.timeout : 60000}")
	Long channelTimeout;
	
	@Autowired
	BulkRequestProcessService bulkRequestProcessService;
	
	@GetMapping("/info")
	public String info() {
		return "Welcome to PNB IMPS";
	}
	
	@PostMapping(value = "/bulkpayment", consumes = MediaType.APPLICATION_JSON_VALUE , produces = MediaType.APPLICATION_JSON_VALUE)
	public DeferredResult<PaymentResponse<ResponseBeneDetailsP2A>> processPayment(@RequestBody PaymentRequest paymentRequest , HttpServletRequest request){
		System.out.println("Request Received>>>>>");
		PaymentResponse<ResponseBeneDetailsP2A> sendJsonResponse = ResponseUtil.sendJsonResponse(null, null, null, paymentRequest, null);
		
		DeferredResult<PaymentResponse<ResponseBeneDetailsP2A>> result = new DeferredResult<>(channelTimeout,sendJsonResponse);
		
		bulkRequestProcessService.processBulkRequest(paymentRequest, result);
	
		
		return result;
		
	}
}
