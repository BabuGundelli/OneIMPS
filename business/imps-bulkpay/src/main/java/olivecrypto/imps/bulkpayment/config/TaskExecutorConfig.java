package olivecrypto.imps.bulkpayment.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

@Configuration
public class TaskExecutorConfig {

	@Autowired
	private Environment env;
	
	 @Bean(name="inReqPay",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getAsyncExecutor2() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("in-ReqPay", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("in-ReqPay", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("ReqPayExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"ReqPayExecutor");
	            
	    }
	 
	 
	 @Bean(name="inReqChk",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getAsyncExecutor3() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("in-ReqChk", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("in-ReqChk", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("ReqChkExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"ReqChkExecutor");           
	    }
	 
	 
	 @Bean(name="inReqValAdd",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getAsyncExecutor4() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("in-ReqValAdd", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("in-ReqValAdd", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("ReqValExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"ReqValExecutor");           
	    }
	 
	 
	 @Bean(name="inRespPay",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getRespAsyncExecutor2() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("in-RespPay", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("in-RespPay", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("RespPayExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"RespPayExecutor");
	            
	    }
	 
	 
	 @Bean(name="inRespChk",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getRespAsyncExecutor3() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("in-RespChk", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("in-RespChk", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("RespChkExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"RespChkExecutor");           
	    }
	 
	 
	 @Bean(name="inRespVal",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getRespAsyncExecutor4() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("in-RespVal", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("in-RespVal", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("RespValExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"RespValExecutor");           
	    }
	 
	 
	 @Bean(name="outReqPay",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getOutReqAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-ReqPay", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-ReqPay", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("OutReqPayExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"OutReqPayExecutor");           
	    }
	 
	 
	 @Bean(name="outReqChk",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getOutReqChkAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-ReqChk", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-ReqChk", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("OutReqChkExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"OutReqChkExecutor");           
	    }
	 
	 @Bean(name="outReqVal",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getOutReqValAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-ReqVal", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-ReqVal", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("OutReqValExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"OutReqValExecutor");           
	    }
	 
	 @Bean(name="inRespList",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getOutRespListAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-RespList", "10")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-RespList", "50")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "100")));
	        executor.setThreadNamePrefix("inRespListExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"inRespListExecutor");           
	    }
	 
	 
	 @Bean(name="smsEx",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getSMSAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("smsEx", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("smsEx", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("SmsExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"SmsExecutor");
	            
	    }
	 
	 @Bean(name="emailEx",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getEmailAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("emailEx", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("emailEx", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("EmailExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"EmailExecutor");            
	    }
	 
	 @Bean(name="revReqPay",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getRevReqAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-RevPay", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-RevPay", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("RevReqPayExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"RevReqPayExecutor");           
	    }
	 
	 @Bean(name="outReqTimeOut",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getTimeOutReqAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-ReqTimeOut", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-ReqTimeOut", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("ReqTimeOutExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"ReqTimeOutExecutor");           
	    }
	 
	 
	 @Bean(name="channelRespTimeOut",destroyMethod="destroy")
	    public OliveAsyncTaskExecutor getchannelTimeOutRespAsyncExecutor() {
	        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	        executor.setCorePoolSize(Integer.parseInt(this.env.getProperty("out-RespTimeOut", "100")));
	        executor.setMaxPoolSize(Integer.parseInt(this.env.getProperty("out-RespTimeOut", "200")));
	        executor.setQueueCapacity(Integer.parseInt(this.env.getProperty("queue-capacity", "1000")));
	        executor.setThreadNamePrefix("RespTimeOutExecutor-");
	        executor.initialize();
	        executor.setAllowCoreThreadTimeOut(true);
	          return new OliveAsyncTaskExecutor(executor,"RespTimeOutExecutor");           
	    }
	 
	 
}
