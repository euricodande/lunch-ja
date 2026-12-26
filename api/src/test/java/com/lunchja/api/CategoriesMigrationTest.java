package com.lunchja.api;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DuplicateKeyException;

import java.sql.SQLException;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional // undoes the inserted rows after each test
public class CategoriesMigrationTest {
    private static final String INSERT = "INSERT INTO categories (name, slug) VALUES (?, ?)";

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void twoCategoriesCannotShareASlug() {
        jdbcTemplate.update(INSERT, "Drinks", "drinks");

        assertThatThrownBy(() -> jdbcTemplate.update(INSERT, "Cold drinks", "drinks"))
                .isInstanceOf(DuplicateKeyException.class);
    }
}
