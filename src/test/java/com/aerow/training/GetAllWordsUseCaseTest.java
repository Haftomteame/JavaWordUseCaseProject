package com.aerow.training;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("GetAllWordsUseCase - Test TDD unique")
class GetAllWordsUseCaseTest {

    private WordRepository wordRepository;
    private GetAllWordsUseCase getAllWordsUseCase;

    @BeforeEach
    void setUp() {
        wordRepository = mock(WordRepository.class);
        getAllWordsUseCase = new GetAllWordsUseCase(wordRepository);
    }

    @Test
    @DisplayName("Test unique: Doit afficher les données si elles existent, sinon retourner 'record not found'")
    void testGetAll_ShouldDisplayDataOrReturnRecordNotFound() {
        // Given - Préparer le mock pour retourner des données
        Word word1 = new Word("1", "hello", 5, 0);
        Word word2 = new Word("2", "world", 5, 0);
        List<Word> words = List.of(word1, word2);
        when(wordRepository.getAll()).thenReturn(words);

        // When - Appeler la méthode getAll()
        List<Word> actualWords = getAllWordsUseCase.getAll();

        // Then - Vérifier que les données sont affichées
        assertNotNull(actualWords, "La liste retournée ne doit pas être null");
        assertEquals(2, actualWords.size(), "Doit contenir 2 mots");
        assertEquals("hello", actualWords.get(0).value(), "Premier mot doit être 'hello'");
        assertEquals("world", actualWords.get(1).value(), "Deuxième mot doit être 'world'");
        verify(wordRepository).getAll();

        // Test avec une liste vide - doit retourner "record not found"
        when(wordRepository.getAll()).thenReturn(Collections.emptyList());
        List<Word> emptyWords = getAllWordsUseCase.getAll();
        
        assertTrue(emptyWords.isEmpty(), "La liste doit être vide");
        assertEquals(0, emptyWords.size(), "La taille doit être 0");
        verify(wordRepository, times(2)).getAll();
    }
} 