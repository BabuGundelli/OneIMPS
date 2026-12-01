package olivecrypto.imps.config;


import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.task.TaskExecutionProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.AsyncTaskExecutor;
import org.springframework.core.task.VirtualThreadTaskExecutor;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
 
@Configuration
@EnableAsync
public class AsyncConfig implements AsyncConfigurer {
 
    private static final Logger log = LoggerFactory.getLogger("olive_thread_pool");
 
    @Value("${spring.threads.virtual.enabled:true}")
    boolean virtualThreadEnabled;
 
    @Value("${olive.async.await-termination-seconds:30}")
    int awaitTerminationSeconds;
 
    @Bean(name = "taskExecutor")
    public AsyncTaskExecutor taskExecutor(TaskExecutionProperties properties) {
 
        if (virtualThreadEnabled) {
            log.info("Using VirtualThreadTaskExecutor for @Async (VT ENABLED)");
 
            // No initialize() call; VirtualThreadTaskExecutor is intentionally lean.
            VirtualThreadTaskExecutor vte = new VirtualThreadTaskExecutor("imps-vt-");
 
            // Wrap to propagate MDC (and extend similarly for SecurityContext if needed)
            return new MdcPropagatingExecutor(vte);
        }
 
        log.info("Using ThreadPoolTaskExecutor for @Async (VT DISABLED)");
 
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(properties.getPool().getCoreSize());
        executor.setMaxPoolSize(properties.getPool().getMaxSize());
        executor.setQueueCapacity(properties.getPool().getQueueCapacity());
        executor.setKeepAliveSeconds((int) properties.getPool().getKeepAlive().getSeconds());
        executor.setThreadNamePrefix("imps-async-");
 
        // MDC propagation via TaskDecorator in the classic pool path
        executor.setTaskDecorator(runnable -> {
            Map<String, String> parent = MDC.getCopyOfContextMap();
            return () -> {
                Map<String, String> previous = MDC.getCopyOfContextMap();
                try {
                    if (parent != null) MDC.setContextMap(parent); else MDC.clear();
                    runnable.run();
                } finally {
                    if (previous != null) MDC.setContextMap(previous); else MDC.clear();
                }
            };
        });
 
        // Back-pressure: run on caller if saturated
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
 
        // Graceful shutdown
        executor.setWaitForTasksToCompleteOnShutdown(true);
        executor.setAwaitTerminationSeconds(awaitTerminationSeconds);
 
        executor.initialize();
        return executor;
    }
 
    @Override
    public AsyncUncaughtExceptionHandler getAsyncUncaughtExceptionHandler() {
        return new AsyncUncaughtExceptionHandler() {
            @Override
            public void handleUncaughtException(Throwable ex, Method method, Object... params) {
                log.error("Uncaught @Async exception in {} with params {}", method, params, ex);
            }
        };
    }
 
    /**
     * Thin wrapper to propagate MDC from the submitting thread into
     * the executing thread (virtual thread in VT mode).
     */
    static class MdcPropagatingExecutor implements AsyncTaskExecutor {
        private final AsyncTaskExecutor delegate;
 
        MdcPropagatingExecutor(AsyncTaskExecutor delegate) {
            this.delegate = delegate;
        }
 
        @Override
        public void execute(Runnable task) {
            delegate.execute(wrap(task));
        }
 
        @Override
        public void execute(Runnable task, long startTimeout) {
            delegate.execute(wrap(task), startTimeout);
        }
 
        @Override
        public Future<?> submit(Runnable task) {
            return delegate.submit(wrap(task));
        }
 
        @Override
        public <T> Future<T> submit(Callable<T> task) {
            return delegate.submit(wrap(task));
        }
 
        private Runnable wrap(Runnable task) {
            Map<String, String> parent = MDC.getCopyOfContextMap();
            return () -> {
                Map<String, String> previous = MDC.getCopyOfContextMap();
                try {
                    if (parent != null) MDC.setContextMap(parent); else MDC.clear();
                    task.run();
                } finally {
                    if (previous != null) MDC.setContextMap(previous); else MDC.clear();
                }
            };
        }
        private <T> Callable<T> wrap(Callable<T> task) {
            Map<String, String> parent = MDC.getCopyOfContextMap();
            return () -> {
                Map<String, String> previous = MDC.getCopyOfContextMap();
                try {
                    if (parent != null) MDC.setContextMap(parent); else MDC.clear();
                    return task.call();
                } finally {
                    if (previous != null) MDC.setContextMap(previous); else MDC.clear();
                }
            };
        }
    }
}