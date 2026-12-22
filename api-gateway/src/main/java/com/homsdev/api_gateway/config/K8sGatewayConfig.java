package com.homsdev.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("k8s")
public class K8sGatewayConfig {

    @Bean
    public RouteLocator k8sRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("account-service", r -> r
                        .path("/api/v1/accounts/**")
                        .uri("http://account-service:8081"))
                .route("account-service-docs", r -> r
                        .path("/api/v1/api-docs/accounts")
                        .filters(f -> f.rewritePath("/api/v1/api-docs/accounts", "/v3/api-docs"))
                        .uri("http://account-service:8081"))
                .route("transaction-service", r -> r
                        .path("/api/v1/transaction/**", "/api/v1/category/**")
                        .uri("http://transaction-service:8082"))
                .route("transaction-service-docs", r -> r
                        .path("/api/v1/api-docs/transactions")
                        .filters(f -> f.rewritePath("/api/v1/api-docs/transactions", "/v3/api-docs"))
                        .uri("http://transaction-service:8082"))
                .build();
    }
}
