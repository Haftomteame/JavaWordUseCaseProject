package com.aerow.training;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;

import java.util.Objects;
import java.util.UUID;

public class IngestWordUseCase {

    private final WordRepository wordRepository;

    public IngestWordUseCase(WordRepository wordRepository) {
        this.wordRepository = Objects.requireNonNull(wordRepository, "wordRepository must not be null");
    }

    public String ingest(String wordValue) {
        Objects.requireNonNull(wordValue, "word must not be null");
        String id = UUID.randomUUID().toString();
       
        int countCapitalLetters = 0;
        for (char c : wordValue.toCharArray()) {
            if (Character.isUpperCase(c)) {
                countCapitalLetters++;
            }
        }
        Word word = new Word(id, wordValue, wordValue.length(), countCapitalLetters);
        wordRepository.save(word);
        return id;
    }
} 