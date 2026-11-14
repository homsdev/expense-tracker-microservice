package com.homsdev.api_gateway.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.cors.reactive.CorsWebFilter;

import reactor.core.publisher.Mono;

class CorsConfigTests {

    private final CorsWebFilter corsWebFilter = new CorsConfig().corsWebFilter();

    @Test
    void allowsPreflightRequestsFromAnyOriginWithoutCredentials() {
        MockServerWebExchange exchange = MockServerWebExchange.from(
                MockServerHttpRequest.options("http://gateway.example/api/v1/accounts")
                        .header(HttpHeaders.ORIGIN, "https://public.example")
                        .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "POST")
                        .build());

        corsWebFilter.filter(exchange, ignored -> Mono.empty()).block();

        HttpHeaders responseHeaders = exchange.getResponse().getHeaders();
        assertEquals("*", responseHeaders.getFirst(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN));
        assertNull(responseHeaders.getFirst(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS));
    }
}
