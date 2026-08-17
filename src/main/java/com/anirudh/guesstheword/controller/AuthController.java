package com.anirudh.guesstheword.controller;


import com.anirudh.guesstheword.dto.LoginRequest;
import com.anirudh.guesstheword.dto.LoginResponse;
import com.anirudh.guesstheword.dto.RegisterRequest;
import com.anirudh.guesstheword.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}