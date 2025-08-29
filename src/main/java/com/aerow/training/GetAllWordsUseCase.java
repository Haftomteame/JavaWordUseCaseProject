package com.aerow.training;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;

import java.util.List;
import java.util.Objects;

public class GetAllWordsUseCase {

    private final WordRepository wordRepository;

    public GetAllWordsUseCase(WordRepository wordRepository) {
        this.wordRepository = Objects.requireNonNull(wordRepository, "wordRepository must not be null");
    }

    public List<Word> getAll() {
        return wordRepository.getAll();
    }
}
