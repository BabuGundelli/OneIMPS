package olivecrypto.imps.meta.benelookup;

import olivecrypto.imps.data.ReqBeneDetailsData;

public interface RespBeneDetailsService {
	void sendResponse(ReqBeneDetailsData reqBeneDetailsData,String benename,String errorcode);

}
