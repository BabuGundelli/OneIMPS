package olivecrypto.imps.config;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * 
 * It works like a event listener.
 * 
 * @author VamsiMamillapally
 */

@Service
public class MessageHandler {

	Logger logger = LoggerFactory.getLogger(this.getClass());

	private final Map<String, ResponseListener> mListeners = new ConcurrentHashMap<>();

	private Map<String, Future<?>> mTimeoutFutures = new ConcurrentHashMap<>();

	ScheduledExecutorService se = Executors.newScheduledThreadPool(1);

	public MessageHandler() {
	}

	public MessageHandler(ScheduledExecutorService exe) {
		super();
		this.se = exe;
	}

	/**
	 * 
	 * Register a key for call back on response or on timeout.
	 * 
	 * @param String           key
	 * 
	 * @param String           timeout
	 * 
	 * @param ResponseListener response listener.
	 * 
	 */

	public void subscribe(final String key, long timeout, final ResponseListener aListener) {

		logger.debug("adding key-"+key);
		if (aListener != null) {
			mListeners.put(key, aListener);
			setupTimeout(key, timeout, aListener);
		}

	}

	/*
	 * 
	 * Let key come from external
	 * 
	 */

	public void publish(String key, Object msg)   {

		try {
			ResponseListener listener = mListeners.remove(key);
			logger.debug("key:{}, foundkey- {}", key, (listener != null));
			if (listener != null) {
				cancelTimeout(key);
				listener.responseReceived(msg);
				return;
			}

			// otherwise (not a notif), we have a late response. Ignore it.
		} catch (Exception e) {
			logger.error("Error while publish -",e);
		}

	}

	public void setupTimeout(final String key, long timeout, final ResponseListener aListener) {

		Runnable runnable = new Runnable() {

			@Override

			public void run() {

				mListeners.remove(key); // avoid leak for response that would never come

				aListener.expired();

			}

		};

		// ensure the timeout listener is executed in the NIO thread since accesses
		// structures

		// also accessed by the NIO thread

		Future<?> future = se.schedule(runnable, timeout, TimeUnit.MILLISECONDS);

		// Storing for future reference so that it can be cancelled when response

		// is available before timeout

		mTimeoutFutures.put(key, future);

	}

	/*
	 * 
	 * Canceling the timeout
	 * 
	 */

	private void cancelTimeout(String key) {

		Future<?> future = mTimeoutFutures.remove(key);

		if (future != null && !future.isDone()) {

			future.cancel(false);

		}

	}


}