package com.lunchja.api.product;

import com.lunchja.api.common.PageResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true) // this class only reads
public class ProductService {
    private final ProductRepository products;

    private final CategoryRepository categories;

    ProductService(ProductRepository products, CategoryRepository categories) {
        this.products = products;
        this.categories = categories;
    }

    public PageResponse<ProductResponse> findProducts(String search, String category, int page, int size) {
        // A fixed order, so no product appears on two pages
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("id"));
        return PageResponse.from(
                products.findActive(search.strip(), category, pageRequest).map(ProductResponse::from)
        );
    }

    public ProductResponse findProduct(String slug) {
        return products.findBySlugAndActiveTrue(slug)
                .map(ProductResponse::from)
                .orElseThrow(() -> new ProductNotFoundException(slug));
    }

    public List<CategoryResponse> findCategories() {
        return categories.findAllByOrderById().stream().map(CategoryResponse::from).toList();
    }
}
