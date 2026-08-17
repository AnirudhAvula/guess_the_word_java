package com.anirudh.guesstheword.dto;

public class GameStartResponse {

    private String gameId;
    private String message;
    private int maxGuesses;

    public GameStartResponse(String gameId, String message, int maxGuesses) {
        this.gameId = gameId;
        this.message = message;
        this.maxGuesses = maxGuesses;
    }

    public String getGameId() {
        return gameId;
    }

    public String getMessage() {
        return message;
    }

    public int getMaxGuesses() {
        return maxGuesses;
    }
}