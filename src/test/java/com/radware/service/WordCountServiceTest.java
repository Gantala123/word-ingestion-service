package com.radware.service;

import com.radware.model.WordCount;
import com.radware.model.WordMessage;
import com.radware.repository.WordCountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class WordCountServiceTest {

    @Mock
    private WordCountRepository wordCountRepository;

    @InjectMocks
    private WordCountService wordCountService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testProcessWordMessage_NewWord() {
        // Arrange
        String word = "test";
        LocalDateTime now = LocalDateTime.now();
        WordMessage message = new WordMessage(word, now);
        
        when(wordCountRepository.findById(word)).thenReturn(Optional.empty());
        when(wordCountRepository.save(any(WordCount.class))).thenAnswer(i -> i.getArgument(0));
        
        // Act
        wordCountService.processWordMessage(message);
        
        // Assert
        verify(wordCountRepository).findById(word);
        verify(wordCountRepository).save(any(WordCount.class));
    }

    @Test
    public void testProcessWordMessage_ExistingWord() {
        // Arrange
        String word = "test";
        LocalDateTime firstTime = LocalDateTime.now().minusDays(1);
        LocalDateTime now = LocalDateTime.now();
        WordMessage message = new WordMessage(word, now);
        WordCount existingWordCount = new WordCount(word, 1, firstTime, firstTime);
        
        when(wordCountRepository.findById(word)).thenReturn(Optional.of(existingWordCount));
        when(wordCountRepository.save(any(WordCount.class))).thenAnswer(i -> i.getArgument(0));
        
        // Act
        wordCountService.processWordMessage(message);
        
        // Assert
        verify(wordCountRepository).findById(word);
        verify(wordCountRepository).save(existingWordCount);
        assertEquals(2, existingWordCount.getCount());
        assertEquals(now, existingWordCount.getLastOccurrence());
        assertEquals(firstTime, existingWordCount.getFirstOccurrence());
    }

    @Test
    public void testGetWordCount_ExistingWord() {
        // Arrange
        String word = "test";
        WordCount wordCount = new WordCount(word, 5, LocalDateTime.now(), LocalDateTime.now());
        
        when(wordCountRepository.findById(word.toLowerCase())).thenReturn(Optional.of(wordCount));
        
        // Act
        Optional<WordCount> result = wordCountService.getWordCount(word);
        
        // Assert
        assertTrue(result.isPresent());
        assertEquals(wordCount, result.get());
        verify(wordCountRepository).findById(word.toLowerCase());
    }

    @Test
    public void testGetWordCount_NonExistingWord() {
        // Arrange
        String word = "nonexistent";
        
        when(wordCountRepository.findById(word.toLowerCase())).thenReturn(Optional.empty());
        
        // Act
        Optional<WordCount> result = wordCountService.getWordCount(word);
        
        // Assert
        assertTrue(result.isEmpty());
        verify(wordCountRepository).findById(word.toLowerCase());
    }
}