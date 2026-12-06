package com.ruch.interviewplatform.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

       http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth
               .requestMatchers(HttpMethod.POST,"/api/v1/auth/register").permitAll()
               .requestMatchers(HttpMethod.GET,"/actuator/health").permitAll()
               .anyRequest().authenticated());

       return http.build();

    }


}
