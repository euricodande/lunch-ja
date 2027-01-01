package com.lunchja.api.auth;

import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private static final Duration TOKEN_LIFETIME = Duration.ofHours(1);

    private final UserRepository users;

    private final PasswordEncoder passwordEncoder;

    private final JwtEncoder jwtEncoder;

    private final String unknownUserHash;

    AuthService(UserRepository users, PasswordEncoder passwordEncoder, JwtEncoder jwtEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
        this.unknownUserHash = passwordEncoder.encode(UUID.randomUUID().toString());
    }

    public TokenResponse login(LoginRequest request) {
        String email = request.email().strip().toLowerCase();
        Optional<User> user = users.findByEmail(email);

        // Check a password even for an unknown email. A faster answer would reveal that the email does not exist
        String hash = user.isPresent() ? user.get().getPasswordHash() : unknownUserHash;
        boolean passwordMatches = passwordEncoder.matches(request.password(), hash);

        if (user.isEmpty() || !passwordMatches) {
            throw new BadCredentialsException("Wrong email or password");
        }
        return createToken(email);
    }

    public TokenResponse createToken(String email) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(TOKEN_LIFETIME);

        // Claims are the facts written inside the token. The subject is who it belongs to
        JwtClaimsSet claims = JwtClaimsSet.builder().subject(email).issuedAt(now).expiresAt(expiresAt).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
        return new TokenResponse(token, expiresAt);
    }
}
