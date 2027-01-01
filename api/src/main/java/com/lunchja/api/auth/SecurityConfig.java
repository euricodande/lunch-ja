package com.lunchja.api.auth;

import java.nio.charset.StandardCharsets;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.HandlerExceptionResolver;

@Configuration
public class SecurityConfig {
    private final SecretKey tokenKey;

    SecurityConfig(@Value("${login.token-secret}") String tokenSecret) {
        if (tokenSecret.length() < 32) {
            throw new IllegalStateException("TOKEN_SECRET must have at least 32 characters");
        }
        this.tokenKey = new SecretKeySpec(tokenSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
    }

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            @Qualifier("handlerExceptionResolver") HandlerExceptionResolver errors
    ) {
        return http
            .authorizeHttpRequests(requests -> requests
                .requestMatchers("/api/admin/**", "/api/auth/renew").authenticated()
                .anyRequest().permitAll())
            .oauth2ResourceServer(server -> server
                .jwt(Customizer.withDefaults()) // check the token with jwtDecoder below
                // Send login errors to ApiExceptionHandler, so they get the same JSON shape
                .authenticationEntryPoint(
                    (request, response, exception) ->
                    errors.resolveException(request, response, null, exception)))
            // Every request brings its own token, so the server remembers nothing
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // CSRF attacks abuse login cookies. We do not use any
            .csrf(csrf -> csrf.disable())
            .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Creates and signs tokens
    @Bean
    JwtEncoder jwtEncoder() {
        return NimbusJwtEncoder.withSecretKey(tokenKey).build();
    }

    // Checks the signature and the expiry time of tokens
    @Bean
    JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder.withSecretKey(tokenKey).build();
    }

}
