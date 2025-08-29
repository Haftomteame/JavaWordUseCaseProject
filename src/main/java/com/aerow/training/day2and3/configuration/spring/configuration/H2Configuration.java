package com.aerow.training.day2and3.configuration.spring.configuration;

import com.aerow.training.day2and3.core.usecase.DefaultGetAllWordsUseCase;
import com.aerow.training.day2and3.core.usecase.DefaultIngestWordUseCase;
import com.aerow.training.day2and3.core.usecase.GetAllWordsUseCase;
import com.aerow.training.day2and3.core.usecase.IngestWordUseCase;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;
import com.aerow.training.day2and3.core.usecase.service.IdGenerator;
// import com.aerow.training.day2and3.infra.generator.IPSSIGeneratorId;
import com.aerow.training.day2and3.infra.inmemory.H2WordRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
@Profile("h2")
public class H2Configuration {

    @Bean
    WordRepository wordRepository(JdbcTemplate jdbcTemplate) {
        return new H2WordRepository(jdbcTemplate);
    }

    // @Bean
    // IdGenerator idGenerator() {
    //     return new IPSSIGeneratorId();
    // }

    @Bean
    IngestWordUseCase ingestWordUseCase(WordRepository wordRepository, IdGenerator idGenerator) {
        return new DefaultIngestWordUseCase(wordRepository, idGenerator);
    }

    @Bean
    GetAllWordsUseCase getAllWordsUseCase(WordRepository wordRepository) {
        return new DefaultGetAllWordsUseCase(wordRepository);
    }
}