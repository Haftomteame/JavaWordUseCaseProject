package com.aerow.training;

// import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

public class IngestWordUseCaseTest {

    private final WordRepository wordRepository = mock(WordRepository.class);

    @Test
    void testIngest() {
        IngestWordUseCase ingestWordUseCase = new IngestWordUseCase(wordRepository);

        String id = ingestWordUseCase.ingest("Java class");

        assertNotNull(id);
        verify(wordRepository).save(argThat(w ->
                w.value().equals("Java class") && w.length() == 10
        ));
        verifyNoMoreInteractions(wordRepository);
    }
} 