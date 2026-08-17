package com.anirudh.guesstheword.dto;

public class UserReportResponse {

    private String date;
    private long wordsTried;
    private long correctGuesses;

    public UserReportResponse(
            String date,
            long wordsTried,
            long correctGuesses) {

        this.date = date;
        this.wordsTried = wordsTried;
        this.correctGuesses = correctGuesses;
    }

    public String getDate() {
        return date;
    }

    public long getWordsTried() {
        return wordsTried;
    }

    public long getCorrectGuesses() {
        return correctGuesses;
    }
}