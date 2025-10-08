package com.radware.service;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Component
public class WordCountClient {

    private final WebClient webClient;

    public WordCountClient(WebClient.Builder webClientBuilder) {
        // Use the service name for Docker networking
        this.webClient = webClientBuilder
                .baseUrl("http://word-count-service:8081/api/count")
                .build();
    }

    // ✅ Only call /add endpoint to increase count
    public void sendWord(String word) {
        try {
            webClient.post()
                    .uri("/add")
                    .bodyValue(Map.of("word", word))
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
            System.out.println("Sent word to Word Count Service: " + word);
        } catch (Exception e) {
            System.err.println("Failed to send word: " + word + " - " + e.getMessage());
        }
    }
}
