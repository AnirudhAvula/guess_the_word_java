package com.anirudh.guesstheword.repository;

import com.anirudh.guesstheword.model.Word;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WordRepository extends MongoRepository<Word, String> {
}