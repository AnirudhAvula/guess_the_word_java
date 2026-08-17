package com.anirudh.guesstheword.service;

import com.anirudh.guesstheword.dto.GameStartResponse;
import com.anirudh.guesstheword.dto.GuessRequest;
import com.anirudh.guesstheword.dto.GuessResponse;
import com.anirudh.guesstheword.model.Game;
import com.anirudh.guesstheword.model.Guess;
import com.anirudh.guesstheword.model.Word;
import com.anirudh.guesstheword.repository.GameRepository;
import com.anirudh.guesstheword.repository.WordRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final WordRepository wordRepository;

    public GameService(
            GameRepository gameRepository,
            WordRepository wordRepository) {

        this.gameRepository = gameRepository;
        this.wordRepository = wordRepository;
    }

    // -----------------------------------------
    // START GAME
    // -----------------------------------------

    public GameStartResponse startGame(String username) {

        LocalDateTime startOfDay =
                LocalDate.now().atStartOfDay();

        LocalDateTime endOfDay =
                LocalDate.now().plusDays(1).atStartOfDay();

        long gamesToday =
                gameRepository.countByUsernameAndStartedAtBetween(
                        username,
                        startOfDay,
                        endOfDay
                );

        if (gamesToday >= 3) {
            throw new RuntimeException(
                    "You can play only 3 games per day"
            );
        }

        List<Word> words = wordRepository.findAll();

        if (words.isEmpty()) {
            throw new RuntimeException("No words available");
        }

        int randomIndex =
                ThreadLocalRandom.current()
                        .nextInt(words.size());

        String secretWord =
                words.get(randomIndex).getWord();

        Game game = new Game();

        game.setUsername(username);
        game.setSecretWord(secretWord);
        game.setStartedAt(LocalDateTime.now());
        game.setWon(false);

        gameRepository.save(game);

        return new GameStartResponse(
                game.getId(),
                "Game started successfully",
                5
        );
    }

    // -----------------------------------------
    // SUBMIT GUESS
    // -----------------------------------------

    public GuessResponse submitGuess(
            String gameId,
            GuessRequest request) {

        Game game = gameRepository.findById(gameId)
                .orElseThrow(() ->
                        new RuntimeException("Game not found"));

        // Check correct user
        if (!game.getUsername()
                .equals(request.getUsername())) {

            throw new RuntimeException(
                    "You cannot play this game"
            );
        }

        // Check whether game already ended
        if (game.getCompletedAt() != null) {

            throw new RuntimeException(
                    "Game is already over"
            );
        }

        String guess =
                request.getGuess().toUpperCase();

        // Validate 5-letter word
        if (!guess.matches("[A-Z]{5}")) {

            throw new RuntimeException(
                    "Guess must contain exactly 5 letters"
            );
        }

        // Maximum 5 guesses
        if (game.getGuesses().size() >= 5) {

            throw new RuntimeException(
                    "Maximum 5 guesses allowed"
            );
        }

        // Calculate result
        List<String> result =
                calculateResult(
                        game.getSecretWord(),
                        guess
                );

        int attemptNumber =
                game.getGuesses().size() + 1;

        Guess newGuess =
                new Guess(
                        guess,
                        attemptNumber,
                        result
                );

        game.getGuesses().add(newGuess);

        // Check whether user won
        boolean correct =
                guess.equals(game.getSecretWord());

        if (correct) {

            game.setWon(true);
            game.setCompletedAt(LocalDateTime.now());

            gameRepository.save(game);

            return new GuessResponse(
                    guess,
                    result,
                    "Congratulations! You guessed the word!",
                    true,
                    true,
                    attemptNumber
            );
        }

        // Fifth attempt failed
        if (attemptNumber == 5) {

            game.setWon(false);
            game.setCompletedAt(LocalDateTime.now());

            gameRepository.save(game);

            return new GuessResponse(
                    guess,
                    result,
                    "Better luck next time!",
                    true,
                    false,
                    attemptNumber
            );
        }

        // Normal incorrect guess
        gameRepository.save(game);

        return new GuessResponse(
                guess,
                result,
                "Try again",
                false,
                false,
                attemptNumber
        );
    }

    // -----------------------------------------
    // GREEN / ORANGE / GREY LOGIC
    // -----------------------------------------

    private List<String> calculateResult(
            String secret,
            String guess) {

        List<String> result =
                new ArrayList<>();

        // Remaining characters in secret word
        int[] remaining =
                new int[26];

        // First pass:
        // Find GREEN letters
        for (int i = 0; i < 5; i++) {

            if (guess.charAt(i)
                    == secret.charAt(i)) {

                result.add("GREEN");

            } else {

                result.add(null);

                int index =
                        secret.charAt(i) - 'A';

                remaining[index]++;
            }
        }

        // Second pass:
        // Find ORANGE / GREY
        for (int i = 0; i < 5; i++) {

            if (result.get(i) != null) {
                continue;
            }

            int index =
                    guess.charAt(i) - 'A';

            if (remaining[index] > 0) {

                result.set(i, "ORANGE");

                remaining[index]--;

            } else {

                result.set(i, "GREY");
            }
        }

        return result;
    }
}