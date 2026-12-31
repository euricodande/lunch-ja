package com.lunchja.api.common;

/** Throw this, or a class that extends it, to answer 404. */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
