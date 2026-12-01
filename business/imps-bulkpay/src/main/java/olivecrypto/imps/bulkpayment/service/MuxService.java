package olivecrypto.imps.bulkpayment.service;

import olivecrypto.imps.bulkpayment.vo.IMPSMessage;

public interface MuxService {
   public void subscribe(String key, long timeout, ResponseListener rl);
   public void publish(IMPSMessage response);
}
