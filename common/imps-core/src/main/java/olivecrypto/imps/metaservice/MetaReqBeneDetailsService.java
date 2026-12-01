package olivecrypto.imps.metaservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.benelookup.ReqBeneDetailsService;
import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqBeneDetailsData;
import olivecrypto.imps.msg.ReqBeneDetails;



@Service
public class MetaReqBeneDetailsService {

	@Autowired(required = false)
	ReqBeneDetailsService reqBeneDetailsService;
	@Async
	public void process(ReqBeneDetails reqBeneDetails ,IMPSReqTrace reqImpsReqTrace) {
		ReqBeneDetailsData data=new ReqBeneDetailsData(reqBeneDetails, reqImpsReqTrace);
		reqBeneDetailsService.process(data);
	}

}
