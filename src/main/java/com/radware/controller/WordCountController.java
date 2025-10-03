package com.radware.controller;

import com.radware.model.WordCount;
import com.radware.service.WordCountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/count")
@CrossOrigin(origins = "*")
public class WordCountController {

    private final WordCountService wordCountService;

    @Autowired
    public WordCountController(WordCountService wordCountService) {
        this.wordCountService = wordCountService;
    }

    @GetMapping("/{word}")
    public ResponseEntity<?> getWordCount(@PathVariable String word) {
        Optional<WordCount> wordCount = wordCountService.getWordCount(word);
        return wordCount
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.ok(new WordCount(word, 0, null, null)));
    }
}