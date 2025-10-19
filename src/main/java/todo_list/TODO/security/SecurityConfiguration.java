package todo_list.TODO.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfiguration {

    // Define in-memory users
    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
            User.withUsername("dheeraj")
                .password("{noop}rathore")   
                .roles("USER", "ADMIN")
                .build()
        );
    }

    // Define security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/login","/h2-console/**").permitAll()
                .requestMatchers("/", "/*todo*/**").hasRole("USER")
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.permitAll());
        http.csrf(csrf -> csrf.disable())
       .headers(headers -> headers.frameOptions(frame -> frame.disable()));
        return http.build(); 
    }
}
