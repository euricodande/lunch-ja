package com.lunchja.api.product;

public record CategoryResponse(String name, String slug) {
    static CategoryResponse from(Category category) {
        return new CategoryResponse(category.getName(), category.getSlug());
    }
}
