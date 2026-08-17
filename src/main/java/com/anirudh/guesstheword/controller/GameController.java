package com.anirudh.guesstheword.controller;

import com.anirudh.guesstheword.dto.GameStartResponse;
import com.anirudh.guesstheword.dto.GuessRequest;
import com.anirudh.guesstheword.dto.GuessResponse;
import com.anirudh.guesstheword.service.GameService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/start")
    public GameStartResponse startGame(
            @RequestParam String username) {

        return gameService.startGame(username);
    }

    @PostMapping("/{gameId}/guess")
    public GuessResponse submitGuess(
            @PathVariable String gameId,
            @RequestBody GuessRequest request) {

        return gameService.submitGuess(
                gameId,
                request
        );
    }
}