package com.hamidi.activity.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.cloud.client.loadbalancer.reactive.ReactorLoadBalancerExchangeFilterFunction;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    @LoadBalanced
    public WebClient.Builder webClient() {
        return WebClient.builder();
    }

    @Bean
    public WebClient userServiceWebClient(
            WebClient.Builder webClientBuilder,
            ReactorLoadBalancerExchangeFilterFunction lbFunction
    ) {
        return webClientBuilder
                .baseUrl("http://USER-SERVICE")
                .filter(lbFunction)
                .build();
    }
}
