package olivecrypto.imps.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import olivecrypto.imps.benelookup.service.BeneLookUpService;
import olivecrypto.imps.benenamelookup.BeneLookUpRequest;
import olivecrypto.imps.benenamelookup.BeneLookUpResponse;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.common.Result;
import olivecrypto.imps.util.Log;
import olivecrypto.imps.util.ReqTraceFields;

@RestController
@RequestMapping({ "/outwardMeta" })
public class BeneLookUpController {

	private Logger log = LoggerFactory.getLogger("ESB");

	BeneLookUpService beneLookUpService;

	public BeneLookUpController(BeneLookUpService beneLookUpService) {
		this.beneLookUpService = beneLookUpService;
	}

	@PostMapping({ "/ReqBeneDetails/txnId:{txnId}" })
	public Result<BeneLookUpResponse> processBeneRequest(@RequestBody BeneLookUpRequest request,@PathVariable("txnId") String txnId) {
        log.info("{} :: {} Received BeneLookUpRequest from channel :{}",request.impsReqTrace.txnId,request.impsReqTrace.apiName,Log.toJson(request));
		request.impsReqTrace = new IMPSReqTrace(txnId,ReqTraceFields.REQBENEDETAILS);
		request.impsReqTrace.addNewEntry(IMPSReqTrace.REQ_TAKEN);
		Result<BeneLookUpResponse> result = new Result<BeneLookUpResponse>();
		BeneLookUpResponse response = new BeneLookUpResponse();
		response.setAckflg("Y");
		response.setTxnid(txnId);
		result.setData(response);
		beneLookUpService.processRequest(request);
		return result;
	}
}
