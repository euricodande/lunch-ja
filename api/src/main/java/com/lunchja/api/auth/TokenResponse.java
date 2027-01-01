package com.lunchja.api.auth;

import java.time.Instant;

/**
 * The web app sends the token with every owner request, and uses expiresAt to ask "Stay logged in?".
 */
public record TokenResponse(String token, Instant expiresAt) {
}
