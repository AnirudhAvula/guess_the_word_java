package com.anirudh.guesstheword.config;

import com.anirudh.guesstheword.model.Role;
import com.anirudh.guesstheword.model.User;
import com.anirudh.guesstheword.model.Word;
import com.anirudh.guesstheword.repository.UserRepository;
import com.anirudh.guesstheword.repository.WordRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeData(
            WordRepository wordRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            // Insert 20 words
            if (wordRepository.count() == 0) {

                String[] words = {
                        "APPLE", "BRAIN", "CHAIR", "CLOUD", "DREAM",
                        "EARTH", "FLAME", "GRAPE", "HOUSE", "LIGHT",
                        "MOUSE", "NIGHT", "PLANT", "QUEEN", "RIVER",
                        "STONE", "TABLE", "TIGER", "WATER", "WORLD"
                };

                for (String word : words) {
                    wordRepository.save(new Word(word));
                }

                System.out.println("20 words inserted.");
            }

            // Create admin
            if (!userRepository.existsByUsername("admin")) {

                User admin = new User(
                        "admin",
                        passwordEncoder.encode("Admin$123"),
                        Role.ADMIN
                );

                userRepository.save(admin);

                System.out.println("Admin user created.");
            }
        };
    }
}