package com.aerow.training.day2and3.infra.inmemory;

import com.aerow.training.day2and3.core.domain.Word;
import com.aerow.training.day2and3.core.usecase.repository.WordRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

public class H2WordRepository implements WordRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<Word> WORD_ROW_MAPPER = (rs,rowNum) ->
            new Word(
                    rs.getString("id"),
                    rs.getString("value"),
                    rs.getInt("length"),
                    // Recalcule défensif du nombre de majuscules si non stocké en DB
                    (int) rs.getString("value").chars().filter(Character::isUpperCase).count()
            );

    public H2WordRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(Word word) {
        jdbcTemplate.update(
                "INSERT INTO WORDS(id, value, length) VALUES(?,?,?)",
                word.id(), word.value(), word.length()
        );
    }

    @Override
    public List<Word> getAll() {
        return jdbcTemplate.query("SELECT id, value, length FROM WORDS", WORD_ROW_MAPPER);
    }
} 