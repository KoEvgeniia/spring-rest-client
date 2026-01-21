package ru.liga.validatorserivce.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import ru.liga.validatorserivce.intreface.CardServiceClient;
import ru.liga.validatorserivce.intreface.LuhnServiceClient;

@Configuration
public class RestClientConfig {
    @Value("${services.url.card-service}")
    private String cardServiceUrl;

    @Value("${services.url.luhn-service}")
    private String luhnServiceUrl;

    @Bean
    public CardServiceClient cardServiceClient() {
        var restClient = RestClient.builder().baseUrl(cardServiceUrl).build();
        var restClientAdapter = RestClientAdapter.create(restClient);
        var httpServiceProxyFactory = HttpServiceProxyFactory.builderFor(restClientAdapter).build();

        return httpServiceProxyFactory.createClient(CardServiceClient.class);
    }

    @Bean
    public LuhnServiceClient luhnServiceClient() {
        var restClient = RestClient.builder().baseUrl(luhnServiceUrl).build();
        var restClientAdapter = RestClientAdapter.create(restClient);
        var httpServiceProxyFactory = HttpServiceProxyFactory.builderFor(restClientAdapter).build();

        return httpServiceProxyFactory.createClient(LuhnServiceClient.class);
    }
}
