package com.homsdev.transactions_service.config;

import com.homsdev.transactions_service.service.client.AccountClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class AccountClientConfig {

    @Bean
    AccountClient accountClient(@Value("${account-service.url}") String accountServiceUrl) {
        RestClient restClient = RestClient.builder().baseUrl(accountServiceUrl).build();
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
        return factory.createClient(AccountClient.class);
    }
}
