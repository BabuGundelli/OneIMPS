package olivecrypto.imps.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import org.springframework.stereotype.Component;

@Component
public class MessageCache<T> {
	
	private final Map<String, T> messageCache = new ConcurrentHashMap<>();
	private Map<String, Future<?>> mTimeoutFutures = new ConcurrentHashMap<>();
	private ScheduledExecutorService se = Executors.newScheduledThreadPool(1);
	private LeaseExpiredListener<T> listener;

	
	public void put(final String key, long leaseTime, final T msg) {
		if (msg != null) {
			messageCache.put(key, msg);
			setupTimeout(key, leaseTime);
		}
	}

	public T get(String key) {
		T msg = messageCache.remove(key);
		if (msg != null) {
			cancelLease(key);
			return msg;
		} else {
			return null;
		}
	}

	private void setupTimeout(final String key, long timeout) {
		Runnable runnable = new Runnable() {
			@Override
			public void run() {
				T msg = messageCache.remove(key);
				listener.expired(msg);
			}
		};
		Future<?> future =se.schedule(runnable, timeout, TimeUnit.MILLISECONDS);
		mTimeoutFutures.put(key, future);
	}
	
	private void cancelLease(String key) {
		Future<?> future = mTimeoutFutures.remove(key);
		if (future != null && !future.isDone()) {
			future.cancel(false);
		}
	}

	public LeaseExpiredListener<T> getListener() {
		return listener;
	}

	public void setListener(LeaseExpiredListener<T> listener) {
		this.listener = listener;
	}
}
