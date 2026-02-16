package com.edgar.challenge.sales.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value;

@Configuration
public class WebClientConfig {

    @Value("${product.service.url:http://localhost:8081/api/products}")
    private String productApiUrl;

    @Bean
    public WebClient productWebClient(){
        return WebClient.builder()
                .baseUrl(productApiUrl)
                .build();
    }
}