package com.anirudh.guesstheword.service;

import com.anirudh.guesstheword.dto.DailyReportResponse;
import com.anirudh.guesstheword.dto.UserReportResponse;
import com.anirudh.guesstheword.model.Game;
import com.anirudh.guesstheword.model.Guess;
import com.anirudh.guesstheword.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ReportService {

    private final GameRepository gameRepository;

    public ReportService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    // -----------------------------------------
    // DAILY REPORT
    // -----------------------------------------

    public DailyReportResponse getDailyReport(
            LocalDate date) {

        LocalDateTime start =
                date.atStartOfDay();

        LocalDateTime end =
                date.plusDays(1).atStartOfDay();

        List<Game> games =
                gameRepository.findByStartedAtBetween(
                        start,
                        end
                );

        // Count unique users
        Set<String> users =
                new HashSet<>();

        long correctGuesses = 0;

        for (Game game : games) {

            users.add(game.getUsername());

            for (Guess guess : game.getGuesses()) {

                if (guess.getWord()
                        .equals(game.getSecretWord())) {

                    correctGuesses++;
                }
            }
        }

        return new DailyReportResponse(
                date.toString(),
                users.size(),
                correctGuesses
        );
    }

    // -----------------------------------------
    // USER REPORT
    // -----------------------------------------

    public List<UserReportResponse> getUserReport(
            String username) {

        List<Game> games =
                gameRepository.findByUsername(username);

        java.util.Map<LocalDate, List<Game>> gamesByDate =
                games.stream()
                        .collect(
                                java.util.stream.Collectors.groupingBy(
                                        game -> game.getStartedAt()
                                                .toLocalDate()
                                )
                        );

        return gamesByDate.entrySet()
                .stream()
                .map(entry -> {

                    LocalDate date = entry.getKey();

                    List<Game> dailyGames =
                            entry.getValue();

                    long correctGuesses = 0;

                    for (Game game : dailyGames) {

                        for (Guess guess : game.getGuesses()) {

                            if (guess.getWord()
                                    .equals(game.getSecretWord())) {

                                correctGuesses++;
                            }
                        }
                    }

                    return new UserReportResponse(
                            date.toString(),
                            dailyGames.size(),
                            correctGuesses
                    );
                })
                .sorted(
                        java.util.Comparator.comparing(
                                UserReportResponse::getDate
                        )
                )
                .toList();
    }
}