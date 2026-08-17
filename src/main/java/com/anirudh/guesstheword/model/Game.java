package com.anirudh.guesstheword.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "games")
public class Game {

    @Id
    private String id;

    private String username;
    private String secretWord;

    private LocalDateTime startedAt;
    private LocalDateTime completedAt;

    private boolean won;

    private List<Guess> guesses = new ArrayList<>();

    public Game() {
    }

    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getSecretWord() {
        return secretWord;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public boolean isWon() {
        return won;
    }

    public List<Guess> getGuesses() {
        return guesses;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setSecretWord(String secretWord) {
        this.secretWord = secretWord;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public void setWon(boolean won) {
        this.won = won;
    }

    public void setGuesses(List<Guess> guesses) {
        this.guesses = guesses;
    }
}