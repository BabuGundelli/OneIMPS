package olivecrypto.imps.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
 
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Value("${actuator.username}")
	String username;
 
	@Value("${actuator.password}")
	String password;
	
	@Value("${actuator.role}")
	String role;
	
    // Password encoder (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
 
    // In-memory users with ENCODED passwords
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
 
        UserDetails actuatorUser =
                User.builder()
                        .username(username)
                        .password(password) //Encrypt PAssword need to keep here.
                        .roles(role)
                        .build();
 
        return new InMemoryUserDetailsManager(actuatorUser);
    }
 
    // Security rules
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
 
        http.securityMatcher("/actuator/**")
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/actuator/health", "/actuator/info").permitAll()
 
                // Secure all other actuator endpoints
                .requestMatchers("/actuator/**").hasRole(role)
 
                // Secure application APIs
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());
 
        return http.build();
    }
    
}
 