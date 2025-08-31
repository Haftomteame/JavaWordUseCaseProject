package com.aerow.training.day2and3.infra.inmemory;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;

import java.util.ArrayList;
import java.util.List;

public class H2WordRepository implements WordRepository {

    private final List<Word> words = new ArrayList<>();

    @Override
    public void save(Word word) {
        words.add(word);
    }

    @Override
    public List<Word> getAll() {
        return new ArrayList<>(words);
    }
} 