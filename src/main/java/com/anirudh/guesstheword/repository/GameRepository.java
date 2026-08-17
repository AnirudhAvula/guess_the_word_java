package com.anirudh.guesstheword.repository;

import com.anirudh.guesstheword.model.Game;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface GameRepository
        extends MongoRepository<Game, String> {

    long countByUsernameAndStartedAtBetween(
            String username,
            LocalDateTime start,
            LocalDateTime end
    );

    List<Game> findByUsername(String username);

    List<Game> findByStartedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
}