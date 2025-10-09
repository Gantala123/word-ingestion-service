package com.radware.wordingestion.controller;

import com.radware.wordingestion.service.TextProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/text")
@CrossOrigin(origins = "*")
public class TextController {

    private final TextProcessingService textProcessingService;

    @Autowired
    public TextController(TextProcessingService textProcessingService) {
        this.textProcessingService = textProcessingService;
    }

    @PostMapping("/process")
    public ResponseEntity<Map<String, Object>> processText(@RequestBody Map<String, String> payload) {
        String text = payload.get("text");
        int wordCount = textProcessingService.processText(text);
        return ResponseEntity.ok(Map.of(
                "message", "Text processed successfully",
                "wordCount", wordCount
        ));
    }
}