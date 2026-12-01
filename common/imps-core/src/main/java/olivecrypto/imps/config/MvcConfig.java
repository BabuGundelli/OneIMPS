package olivecrypto.imps.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Configuration
@EnableWebMvc@Slf4j
public class MvcConfig implements WebMvcConfigurer {
	
	@Value("${imps.signer.file}")
	String impsSignerFile;
	
	@Value("${imps.signer.skip}")
	String skipSigner;
	@PostConstruct
	public void inti() {
		log.info(this.getClass()+" Public certificate path --->"+impsSignerFile);
		log.info("imps.signer.skip -->"+skipSigner);
	}
	
	@Override
	public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
		configurer.defaultContentType(MediaType.APPLICATION_XML); // Set default content type
		configurer.mediaType("xml", MediaType.APPLICATION_XML); // Define media type for XML
		configurer.mediaType("json", MediaType.APPLICATION_JSON); // Define media type for JSON
	}
	
	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/imps/**") 
			.allowedMethods("GET", "POST") // Allowed HTTP methods
			.allowedHeaders("*") // Allowed request headers
			.allowCredentials(false) 
			.maxAge(3600); 
	}
	
	
	@Bean
    public FilterRegistrationBean<ImpsAuthFilter> impsAuthFilterReg(ImpsAuthFilter filter) throws Exception {
        FilterRegistrationBean<ImpsAuthFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(filter);
        registrationBean.addUrlPatterns("/imps/*", "/udir/*", "/benenamelookup/*");
        registrationBean.setOrder(1); // filter execution order
        return registrationBean;
    }
 
	@Bean
	public ImpsAuthFilter impsAuthFilter(
	        @Value("${imps.signer.file}") String impsSignerFile,
	        @Value("${imps.signer.skip}") String skipSigner) throws Exception {

	    return new ImpsAuthFilter(impsSignerFile, skipSigner);
	}

}