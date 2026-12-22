package com.homsdev.api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("local")
public class GatewayConfig {

    @Bean
    public RouteLocator routeLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("account-service", r -> r
                        .path("/api/v1/accounts/**")
                        .uri("http://localhost:8082"))
                .route("account-service-docs", r -> r
                        .path("/api/v1/api-docs/accounts")
                        .filters(f -> f.rewritePath("/api/v1/api-docs/accounts", "/v3/api-docs"))
                        .uri("http://localhost:8082"))
                .route("transaction-service", r -> r
                        .path("/api/v1/transaction/**", "/api/v1/category/**")
                        .uri("http://localhost:8081"))
                .route("transaction-service-docs", r -> r
                        .path("/api/v1/api-docs/transactions")
                        .filters(f -> f.rewritePath("/api/v1/api-docs/transactions", "/v3/api-docs"))
                        .uri("http://localhost:8081"))
                .build();
    }
}
