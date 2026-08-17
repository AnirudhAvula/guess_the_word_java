package com.anirudh.guesstheword.dto;

import java.util.List;

public class GuessResponse {

    private String guess;
    private List<String> result;
    private String message;
    private boolean gameOver;
    private boolean won;
    private int attemptsUsed;

    public GuessResponse(
            String guess,
            List<String> result,
            String message,
            boolean gameOver,
            boolean won,
            int attemptsUsed) {

        this.guess = guess;
        this.result = result;
        this.message = message;
        this.gameOver = gameOver;
        this.won = won;
        this.attemptsUsed = attemptsUsed;
    }

    public String getGuess() {
        return guess;
    }

    public List<String> getResult() {
        return result;
    }

    public String getMessage() {
        return message;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isWon() {
        return won;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }
}