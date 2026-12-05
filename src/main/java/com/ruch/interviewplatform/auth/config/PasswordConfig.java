package com.ruch.interviewplatform.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PasswordConfig {

    @Bean
    private String bcryptPassword(String password){


        return password;
    }






}
