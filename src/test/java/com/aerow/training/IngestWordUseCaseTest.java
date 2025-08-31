package com.aerow.training;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@DisplayName("IngestWordUseCase - Test TDD avec Assertions")
class IngestWordUseCaseTest {

    private WordRepository wordRepository;
    private IngestWordUseCase ingestWordUseCase;

    @BeforeEach
    void setUp() {
        wordRepository = mock(WordRepository.class);
        ingestWordUseCase = new IngestWordUseCase(wordRepository);
    }

    @Test
    @DisplayName("Test unique: Doit ingérer un mot et retourner un ID unique")
    void testIngest_ShouldIngestWordAndReturnUniqueId() {
        // Given - Préparer le mot à ingérer
        String wordValue = "Java class";

        // When - Appeler la méthode ingest()
        String id = ingestWordUseCase.ingest(wordValue);

        // Then - Vérifier que l'ID est retourné et le mot est sauvegardé
        assertNotNull(id, "L'ID retourné ne doit pas être null");
        assertFalse(id.isEmpty(), "L'ID ne doit pas être vide");
        assertTrue(id.length() > 0, "L'ID doit avoir une longueur > 0");
        
        // Vérifier que le repository a été appelé pour sauvegarder le mot
        verify(wordRepository).save(any(Word.class));
        verifyNoMoreInteractions(wordRepository);
    }

    @Test
    @DisplayName("Test avec mot vide - Doit gérer correctement")
    void testIngest_WithEmptyWord_ShouldHandleCorrectly() {
        // Given - Mot vide
        String emptyWord = "";

        // When - Appeler ingest avec un mot vide
        String id = ingestWordUseCase.ingest(emptyWord);

        // Then - Vérifier le comportement
        assertNotNull(id, "L'ID retourné ne doit pas être null");
        assertFalse(id.isEmpty(), "L'ID ne doit pas être vide");
        verify(wordRepository).save(any(Word.class));
    }

    @Test
    @DisplayName("Test avec mot null - Doit lever une exception")
    void testIngest_WithNullWord_ShouldThrowException() {
        // Given & When & Then - Vérifier que l'exception est levée
        assertThrows(
            NullPointerException.class, 
            () -> ingestWordUseCase.ingest(null),
            "Une NullPointerException doit être levée quand le mot est null"
        );
        
        // Vérifier qu'aucune interaction avec le repository n'a eu lieu
        verifyNoInteractions(wordRepository);
    }
} 