package com.radware.service;

import com.radware.model.WordCount;
import com.radware.model.WordMessage;
import com.radware.repository.WordCountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class WordCountService {

    private final WordCountRepository wordCountRepository;

    @Autowired
    public WordCountService(WordCountRepository wordCountRepository) {
        this.wordCountRepository = wordCountRepository;
    }

    public void processWordMessage(WordMessage message) {
        String word = message.getWord();
        LocalDateTime timestamp = message.getTimestamp();

        Optional<WordCount> existingWordCount = wordCountRepository.findById(word);

        if (existingWordCount.isPresent()) {
            WordCount wordCount = existingWordCount.get();
            wordCount.setCount(wordCount.getCount() + 1);
            wordCount.setLastOccurrence(timestamp);
            wordCountRepository.save(wordCount);
        } else {
            WordCount newWordCount = new WordCount(word, 1, timestamp, timestamp);
            wordCountRepository.save(newWordCount);
        }
    }

    public Optional<WordCount> getWordCount(String word) {
        return wordCountRepository.findById(word.toLowerCase());
    }
}