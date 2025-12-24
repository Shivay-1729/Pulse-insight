package com.pulseInsight.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class ApiConfig {

    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate ();
    }
}
