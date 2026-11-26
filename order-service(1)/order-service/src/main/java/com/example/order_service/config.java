package com.example.order_service;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class config {

    @Bean
//    @LoadBalanced
    @SuppressWarnings("deprication")
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
//    @LoadBalanced
    public WebClient webClient() {
        return WebClient.builder().baseUrl("http://localhost:8081").build();
    }
}
