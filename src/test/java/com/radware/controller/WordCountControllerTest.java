package com.radware.controller;

import com.radware.model.WordCount;
import com.radware.service.WordCountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

public class WordCountControllerTest {

    @Mock
    private WordCountService wordCountService;

    @InjectMocks
    private WordCountController wordCountController;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetWordCount_ExistingWord() {
        // Arrange
        String word = "test";
        LocalDateTime now = LocalDateTime.now();
        WordCount wordCount = new WordCount(word, 5, now, now);
        
        when(wordCountService.getWordCount(word)).thenReturn(Optional.of(wordCount));
        
        // Act
        ResponseEntity<?> response = wordCountController.getWordCount(word);
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(wordCount, response.getBody());
    }

    @Test
    public void testGetWordCount_NonExistingWord() {
        // Arrange
        String word = "nonexistent";
        
        when(wordCountService.getWordCount(word)).thenReturn(Optional.empty());
        
        // Act
        ResponseEntity<?> response = wordCountController.getWordCount(word);
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        WordCount responseBody = (WordCount) response.getBody();
        assertEquals(word, responseBody.getWord());
        assertEquals(0, responseBody.getCount());
    }
}