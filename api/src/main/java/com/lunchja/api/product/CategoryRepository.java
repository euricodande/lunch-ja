package com.lunchja.api.product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Spring builds the query from the name: findAll + By (no filter) + OrderById (sort by id)
    List<Category> findAllByOrderById();
}
