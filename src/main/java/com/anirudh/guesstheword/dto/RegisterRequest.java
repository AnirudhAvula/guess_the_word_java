package com.anirudh.guesstheword.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotBlank
    @Size(min = 5)
    @Pattern(regexp = "^[A-Za-z]+$")
    private String username;

    @NotBlank
    @Size(min = 5)
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[$%*]).+$")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}