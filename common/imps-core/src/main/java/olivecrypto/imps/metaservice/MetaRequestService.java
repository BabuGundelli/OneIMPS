package olivecrypto.imps.metaservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import olivecrypto.imps.common.IMPSReqTrace;
import olivecrypto.imps.data.ReqValAddData;
import olivecrypto.imps.msg.ReqValAdd;
import olivecrypto.imps.valadd.ReqValAddService;

@Service
public class MetaRequestService {
	
	@Autowired(required = false)
	ReqValAddService reqValAddService;

	@Async
	public void reqValAdd(ReqValAdd req, IMPSReqTrace impsReqTrace) {
		ReqValAddData data= new ReqValAddData(req,impsReqTrace);
		reqValAddService.process(data);
	}
}
