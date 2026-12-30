package com.lunchja.api.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // An empty search or category means "show everything"
    @EntityGraph(attributePaths = "category") // loads the categories in the same query
    @Query("""
			SELECT p FROM Product p
			WHERE p.active = true
			AND (:category = '' OR p.category.slug = :category)
			AND (LOCATE(LOWER(:search), LOWER(p.name)) > 0
			    OR LOCATE(LOWER(:search), LOWER(p.description)) > 0)
			""")
    Page<Product> findActive(String search, String category, Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Optional<Product> findBySlugAndActiveTrue(String slug);
}
