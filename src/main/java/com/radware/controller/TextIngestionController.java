package com.radware.controller;

import com.radware.config.RabbitMQConfig;
import com.radware.model.WordMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/ingest")
@CrossOrigin(origins = "*")
public class TextIngestionController {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public TextIngestionController(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/text")
    public ResponseEntity<?> ingestText(@RequestBody Map<String, String> payload) {
        String text = payload.get("text");
        if (text == null || text.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Text cannot be empty");
        }

        String[] words = text.toLowerCase().split("\\s+");
        for (String word : words) {
            // Remove punctuation and process only non-empty words
            word = word.replaceAll("[^a-zA-Z0-9]", "").trim();
            if (!word.isEmpty()) {
                WordMessage message = new WordMessage(word, LocalDateTime.now());
                rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY, message);
            }
        }

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Text processed successfully");
        return ResponseEntity.ok(response);
    }
}