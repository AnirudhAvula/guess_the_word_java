package com.anirudh.guesstheword.dto;

public class DailyReportResponse {

    private String date;
    private long numberOfUsers;
    private long correctGuesses;

    public DailyReportResponse(
            String date,
            long numberOfUsers,
            long correctGuesses) {

        this.date = date;
        this.numberOfUsers = numberOfUsers;
        this.correctGuesses = correctGuesses;
    }

    public String getDate() {
        return date;
    }

    public long getNumberOfUsers() {
        return numberOfUsers;
    }

    public long getCorrectGuesses() {
        return correctGuesses;
    }
}