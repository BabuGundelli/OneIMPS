package olivecrypto.imps.bulkpayment.api;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit; 
 
public class FutureResult<T> extends CompletableFuture<T> {
 
	/*
	 * Need to link with scheduler
	 */
	public void timeoutAfter(long timeout, TimeUnit unit) {
	    //CompletableFuture<T> result = new CompletableFuture<T>();
	    //delayer.schedule(() -> result.completeExceptionally(new TimeoutException()), timeout, unit);
	     
	}
	
}
