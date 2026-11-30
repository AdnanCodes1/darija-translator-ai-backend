package org.mql.genai.darijatranslator.config;

import com.google.genai.Client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {

    @Value("${gemini.api-key:}")
    private String apiKey;

    @Bean
    public Client geminiClient() {
        String effectiveKey = (apiKey != null && !apiKey.isBlank()) ? apiKey : "dummy-key-for-init";
        return Client.builder()
                .apiKey(effectiveKey)
                .build();
    }
}
