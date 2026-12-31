package com.lunchja.api.common;

/** One mistake in what the visitor sent: which field, and what to do about it. */
public record FieldProblem(String field, String message) {
}
