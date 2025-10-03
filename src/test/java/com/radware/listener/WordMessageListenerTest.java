package com.radware.listener;

import com.radware.model.WordMessage;
import com.radware.service.WordCountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;

import static org.mockito.Mockito.verify;

public class WordMessageListenerTest {

    @Mock
    private WordCountService wordCountService;

    @InjectMocks
    private WordMessageListener wordMessageListener;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testReceiveMessage() {
        // Arrange
        String word = "test";
        LocalDateTime now = LocalDateTime.now();
        WordMessage message = new WordMessage(word, now);
        
        // Act
        wordMessageListener.receiveMessage(message);
        
        // Assert
        verify(wordCountService).processWordMessage(message);
    }
}