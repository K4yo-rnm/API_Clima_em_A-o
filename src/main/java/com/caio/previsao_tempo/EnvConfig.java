package com.caio.previsao_tempo;

import org.springframework.context.annotation.Configuration;

import io.github.cdimascio.dotenv.Dotenv;

@Configuration 
public class EnvConfig {
        public EnvConfig() {
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        String apiKey = dotenv.get("WEATHER_API_KEY");

        if (apiKey != null && !apiKey.isBlank()) {
            System.setProperty("WEATHER_API_KEY", apiKey);
        }
    }
}
