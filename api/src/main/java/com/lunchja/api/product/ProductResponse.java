package com.lunchja.api.product;

/** What customers may see of a product. */
public record ProductResponse(
    Long id,
    String name,
    String slug,
    String description,
    int priceCents,
    String imageUrl,
    int stockQuantity,
    int lowStockThreshold,
    CategoryResponse category
) {
    static ProductResponse from(Product product) {
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getSlug(),
            product.getDescription(),
            product.getPriceCents(),
            product.getImageUrl(),
            product.getStockQuantity(),
            product.getLowStockThreshold(),
            CategoryResponse.from(product.getCategory())
        );
    }
}
