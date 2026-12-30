package com.lunchja.api.product;

import java.util.List;

import com.lunchja.api.common.PageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ProductController {
    private final ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    PageResponse<ProductResponse> findProducts(
        @RequestParam(defaultValue = "") String search,
        @RequestParam(defaultValue = "") String category,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "12") int size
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
