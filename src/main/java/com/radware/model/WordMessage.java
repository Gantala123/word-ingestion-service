package com.radware.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class WordMessage implements Serializable {
    private String word;
    private LocalDateTime timestamp;

    public WordMessage() {
    }

    public WordMessage(String word, LocalDateTime timestamp) {
        this.word = word;
        this.timestamp = timestamp;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}