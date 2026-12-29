package com.lunchja.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional // undoes every change after each test
public class DatabaseSchemaTest {
    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void demoDataIsLoaded() {
        assertThat(count("SELECT count(*) FROM categories")).isEqualTo(4);
        assertThat(count("SELECT count(*) FROM products")).isEqualTo(20);
        assertThat(count("SELECT price_cents FROM products WHERE slug = 'hot-dog'")).isEqualTo(3000);
        assertThat(count("SELECT stock_quantity FROM products WHERE slug = 'orange-soda'")).isZero();
    }

    @Test
    void stockHistoryExplainsEveryStockNumber() {
        int mismatches = count("""
            SELECT count(*) FROM products p
            WHERE p.stock_quantity <> (
                SELECT coalesce(sum(m.quantity_change), 0)
                FROM stock_movements m WHERE m.product_id = p.id
            )
        """);

        assertThat(mismatches).isZero();
    }

    @Test
    void stockCannotGoBelowZero() {
        assertRefused("UPDATE products SET stock_quantity = -1 WHERE slug = 'hot-dog'");
    }

    @Test
    void nameLongerThan40CharactersIsRefused() {
        assertRefused("UPDATE products SET name = repeat('a', 41) WHERE slug = 'hot-dog'");
    }

    @Test
    void descriptionLongerThan60CharactersIsRefused() {
        assertRefused("UPDATE products SET description = repeat('a', 61) WHERE slug = 'hot-dog'");
    }

    @Test
    void twoProductsCannotShareASlug() {
        assertRefused("UPDATE products SET slug = 'chip-roll' WHERE slug = 'hot-dog'");
    }

    @Test
    void twoCategoriesCannotShareASlug() {
        assertRefused("INSERT INTO categories (name, slug) VALUES ('Cold drinks', 'drinks')");
    }

    @Test
    void categoryWithProductsCannotBeDeleted() {
        assertRefused("DELETE FROM categories WHERE slug = 'drinks'");
    }

    @Test
    void orderReferenceCannotUseLookalikeCharacters() {
        assertRefused("""
            INSERT INTO orders (reference, checkout_key, customer_name, customer_phone, total_cents)
            VALUES ('7KO4', gen_random_uuid(), 'Test Person', '000', 3000)
        """);
    }

    private int count(String sql) {
        return jdbc.queryForObject(sql, Integer.class);
    }

    private void assertRefused(String sql) {
        assertThatThrownBy(() -> jdbc.update(sql)).isInstanceOf(DataIntegrityViolationException.class);
    }
}
