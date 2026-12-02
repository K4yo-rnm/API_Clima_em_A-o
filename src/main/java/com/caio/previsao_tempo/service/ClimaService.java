package com.caio.previsao_tempo.service;

import com.caio.previsao_tempo.dto.ClimaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;

@Service
public class ClimaService {

    private final RestClient restClient;
    private final String apiKey;

    public ClimaService(
            RestClient weatherRestClient,
            @Value("${weather.api.key}") String apiKey) {

        this.restClient = weatherRestClient;
        this.apiKey = apiKey;
    }

    public ClimaResponse consultarClima(String cidade) {

        JsonNode resposta = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/current.json")
                        .queryParam("key", apiKey)
                        .queryParam("q", cidade)
                        .queryParam("lang", "pt")
                        .build())
                .retrieve()
                .body(JsonNode.class);

        JsonNode local = resposta.get("location");
        JsonNode clima = resposta.get("current");

        return new ClimaResponse(
                local.get("name").stringValue(),
                local.get("region").stringValue(),
                local.get("country").stringValue(),
                clima.get("temp_c").doubleValue(),
                clima.get("feelslike_c").doubleValue(),
                clima.get("humidity").intValue(),
                clima.get("condition").get("text").stringValue(),
                clima.get("wind_kph").doubleValue(),
                clima.get("last_updated").stringValue());
    }
}
