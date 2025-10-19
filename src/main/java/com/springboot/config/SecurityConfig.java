package com.springboot.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
          .csrf(AbstractHttpConfigurer::disable) 
          .authorizeHttpRequests(auth -> auth
        
        	  .requestMatchers("/sendMail", "/sendMailWithAttachment").permitAll()
       
              .anyRequest().authenticated()
          )
      
          .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
