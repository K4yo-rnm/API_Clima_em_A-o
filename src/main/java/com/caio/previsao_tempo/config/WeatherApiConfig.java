package com.caio.previsao_tempo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration 
public class WeatherApiConfig {
    
    @Bean
    public RestClient weatherRestClient(@Value("${weather.api.url}") String url) {
        return RestClient.builder()
                .baseUrl(url)
                .build();
    }

}
