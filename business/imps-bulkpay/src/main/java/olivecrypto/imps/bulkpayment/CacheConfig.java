//package olivecrypto.imps.bulkpayment;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import olivecrypto.imps.bulkpayment.cache.LeaseExpiredListener;
//import olivecrypto.imps.bulkpayment.cache.LeasedMessageCache;
//
//
//@Configuration
//public class CacheConfig {
//
//	@Bean
//	LeasedMessageCache<Object> getLeasedMessageCache(){
//	   LeasedMessageCache<Object> objCache=new LeasedMessageCache<>();
//		objCache.setListener(new LeaseExpiredListener<Object>() {
//			@Override
//			public void expired(Object originalMessage) {
//				 System.out.println("Lease Expired:"+originalMessage);
//			}
//		});
//	  return objCache;
// 	}
//}
