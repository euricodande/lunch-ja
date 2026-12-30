package com.lunchja.api.product;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.lunchja.api.TestcontainersConfiguration;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
@Transactional // undoes every change after each test
public class ProductApiTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void firstPageShows12Of20Products() throws Exception {
        mockMvc.perform(get("/api/products"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.items", hasSize(12)))
            .andExpect(jsonPath("$.items[0].name").value("Hot Dog"))
            .andExpect(jsonPath("$.items[0].priceCents").value(3000))
            .andExpect(jsonPath("$.items[0].category.slug").value("hot-food"))
            .andExpect(jsonPath("$.totalItems").value(20))
            .andExpect(jsonPath("$.totalPages").value(2));
    }

    @Test
    void secondPageShowsTheOther8() throws Exception {
        mockMvc.perform(get("/api/products").param("page", "1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.items", hasSize(8)));
    }

    @Test
    void searchIgnoresCapitalLetters() throws Exception {
        mockMvc.perform(get("/api/products").param("search", "DOUGHNUT"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.totalItems").value(2));
    }

    @Test
    void searchTreatsPercentAsNormalText() throws Exception {
        mockMvc.perform(get("/api/products").param("search", "%"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.totalItems").value(0));
    }

    @Test
    void searchAndCategoryWorkTogether() throws Exception {
        mockMvc.perform(get("/api/products").param("search", "choc").param("category", "drinks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.items", hasSize(1)))
            .andExpect(jsonPath("$.items[0].slug").value("hot-chocolate"));
    }

    @Test
    void oneProductIsFoundByItsSlug() throws Exception {
        mockMvc.perform(get("/api/products/hot-dog"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.name").value("Hot Dog"))
            .andExpect(jsonPath("$.stockQuantity").value(12))
            // internal fields must stay inside
            .andExpect(jsonPath("$.active").doesNotExist())
            .andExpect(jsonPath("$.createdAt").doesNotExist());
    }

    @Test
    void unknownProductReturns404() throws Exception {
        mockMvc.perform(get("/api/products/sushi")).andExpect(status().isNotFound());
    }

    @Test
    void archivedProductIsHiddenEverywhere() throws Exception {
        jdbc.update("UPDATE products SET active = false WHERE slug = 'hot-dog'");

        mockMvc.perform(get("/api/products")).andExpect(jsonPath("$.totalItems").value(19));
        mockMvc.perform(get("/api/products/hot-dog")).andExpect(status().isNotFound());
    }

    @Test
    void categoriesAreInMenuOrder() throws Exception {
        mockMvc.perform(get("/api/categories"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(4)))
            .andExpect(jsonPath("$[0].name").value("Hot food"));
    }
}
