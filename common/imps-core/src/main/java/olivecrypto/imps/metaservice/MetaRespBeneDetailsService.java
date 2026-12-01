package olivecrypto.imps.metaservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.benelookup.RespBeneDetailsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.RespBeneDetailsData;
import olivecrypto.imps.msg.RespBeneDetails;



@Service
public class MetaRespBeneDetailsService {

	@Autowired(required = false)
	RespBeneDetailsService respBeneDetailsService;
	@Async
	public void process(RespBeneDetails respBeneDetails,IMPSReqTrace impsReqTrace) {
		RespBeneDetailsData data=new RespBeneDetailsData(respBeneDetails, impsReqTrace);
		respBeneDetailsService.process(data);
	}

}
