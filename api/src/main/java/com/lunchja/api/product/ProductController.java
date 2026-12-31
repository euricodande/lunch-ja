package com.lunchja.api.product;

import java.util.List;

import com.lunchja.api.common.PageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import org.hibernate.validator.constraints.Range;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Example: /api/products?search=choc&category=drinks&page=0
    @GetMapping("/products")
    PageResponse<ProductResponse> findProducts(
        @RequestParam(defaultValue = "") @Size(max = 50, message = "Use at most 50 characters") String search,
        @RequestParam(defaultValue = "") String category,
        @RequestParam(defaultValue = "0") @Range(min = 0, max = 1000, message = "Use 0 to 1000") int page,
        @RequestParam(defaultValue = "12") @Range(min = 1, max = 50, message = "Use 1 to 50") int size
    ) {
        return productService.findProducts(search, category, page, size);
    }

    @GetMapping("/products/{slug}")
    ProductResponse findProduct(@PathVariable String slug) {
        return productService.findProduct(slug);
    }

    @GetMapping("/categories")
    List<CategoryResponse> findCategories() {
        return productService.findCategories();
    }
}
