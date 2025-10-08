package com.radware.controller;

import org.springframework.web.bind.annotation.*;

import com.radware.service.WordCountClient;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ingest")
@CrossOrigin(origins = "http://localhost:3000")
public class IngestionController {

    private final WordCountClient wordCountClient;

    public IngestionController(WordCountClient wordCountClient) {
        this.wordCountClient = wordCountClient;
    }

    // ✅ This endpoint accepts text, splits into words, and sends each to count service
    @PostMapping("/text")
    public String ingestText(@RequestBody String text) {
        List<String> words = Arrays.stream(text.split("\\W+"))
                                   .filter(word -> !word.isEmpty())
                                   .map(String::toLowerCase)
                                   .collect(Collectors.toList());

        words.forEach(wordCountClient::sendWord);
        return "Processed " + words.size() + " words successfully.";
    }
}
