package com.radware.wordingestion.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class TextProcessingService {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public TextProcessingService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public int processText(String text) {
        if (text == null || text.trim().isEmpty()) {
            return 0;
        }

        // Parse text into words
        List<String> words = parseText(text);
        
        // Send each word to the Word Count Service via RabbitMQ
        for (String word : words) {
            rabbitTemplate.convertAndSend("word-exchange", "word.count", word);
        }
        
        return words.size();
    }

    private List<String> parseText(String text) {
        // Split text by whitespace and remove punctuation
        return Arrays.stream(text.toLowerCase().split("\\s+"))
                .map(word -> word.replaceAll("[^a-zA-Z0-9]", ""))
                .filter(word -> !word.isEmpty())
                .toList();
    }
}