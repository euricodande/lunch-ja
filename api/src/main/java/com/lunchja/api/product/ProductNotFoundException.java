package com.lunchja.api.product;

import com.lunchja.api.common.NotFoundException;

public class ProductNotFoundException extends NotFoundException {
    public ProductNotFoundException(String slug) {
        super("No product with slug " + slug);
    }
}
