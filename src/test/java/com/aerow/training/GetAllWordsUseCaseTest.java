package com.aerow.training;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class GetAllWordsUseCaseTest {

    private final WordRepository wordRepository = mock(WordRepository.class);

    @Test
    void testGetAll() {
        when(wordRepository.getAll()).thenReturn(List.of(new Word("1", "hello", 5, 0)));
        GetAllWordsUseCase getAllWordsUseCase = new GetAllWordsUseCase(wordRepository);

        List<Word> words = getAllWordsUseCase.getAll();

        assertEquals(1, words.size());
        assertEquals("1", words.get(0).id());
        assertEquals("hello", words.get(0).value());
        assertEquals(5, words.get(0).length());
        verify(wordRepository).getAll();
        verifyNoMoreInteractions(wordRepository);
    }
} 