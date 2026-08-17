package com.anirudh.guesstheword.model;

import java.time.LocalDateTime;
import java.util.List;

public class Guess {

    private String word;
    private int attemptNumber;
    private List<String> result;
    private LocalDateTime createdAt;

    public Guess() {
    }

    public Guess(String word, int attemptNumber, List<String> result) {
        this.word = word;
        this.attemptNumber = attemptNumber;
        this.result = result;
        this.createdAt = LocalDateTime.now();
    }

    public String getWord() {
        return word;
    }

    public int getAttemptNumber() {
        return attemptNumber;
    }

    public List<String> getResult() {
        return result;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}