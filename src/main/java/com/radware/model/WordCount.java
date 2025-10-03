package com.radware.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class WordCount {

    @Id
    private String word;
    private long count;
    private LocalDateTime firstOccurrence;
    private LocalDateTime lastOccurrence;

    public WordCount() {
    }

    public WordCount(String word, long count, LocalDateTime firstOccurrence, LocalDateTime lastOccurrence) {
        this.word = word;
        this.count = count;
        this.firstOccurrence = firstOccurrence;
        this.lastOccurrence = lastOccurrence;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public long getCount() {
        return count;
    }

    public void setCount(long count) {
        this.count = count;
    }

    public LocalDateTime getFirstOccurrence() {
        return firstOccurrence;
    }

    public void setFirstOccurrence(LocalDateTime firstOccurrence) {
        this.firstOccurrence = firstOccurrence;
    }

    public LocalDateTime getLastOccurrence() {
        return lastOccurrence;
    }

    public void setLastOccurrence(LocalDateTime lastOccurrence) {
        this.lastOccurrence = lastOccurrence;
    }
}