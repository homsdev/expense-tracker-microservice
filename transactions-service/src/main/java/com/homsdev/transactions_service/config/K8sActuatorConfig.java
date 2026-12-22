package com.homsdev.transactions_service.config;

import java.util.Set;

import org.springframework.boot.actuate.autoconfigure.endpoint.web.WebEndpointProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("k8s")
public class K8sActuatorConfig {

    @Bean
    @Primary
    public WebEndpointProperties k8sWebEndpointProperties() {
        WebEndpointProperties properties = new WebEndpointProperties();
        properties.getExposure().setInclude(Set.of("health", "info"));
        return properties;
    }
}
