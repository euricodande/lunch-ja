package com.lunchja.api.auth;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Duration;
import java.time.Instant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.lunchja.api.TestcontainersConfiguration;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
public class OwnerLoginTest {
    // These match src/test/resources/config/application.properties
    private static final String EMAIL = "owner@example.com";

    private static final String PASSWORD = "test-password";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository users;

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtEncoder jwtEncoder;

    @Test
    void passwordIsStoredAsAHash() {
        String hash = users.findByEmail(EMAIL).orElseThrow().getPasswordHash();

        assertThat(hash).startsWith("$2a$").doesNotContain(PASSWORD);
    }

    @Test
    void correctLoginReturnsAToken() throws Exception {
        login(EMAIL, PASSWORD).andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.expiresAt").isNotEmpty());
    }

    @Test
    void capitalLettersInTheEmailDoNotMatter() throws Exception {
        login("Owner@Example.com", PASSWORD).andExpect(status().isOk());
    }

    @Test
    void wrongPasswordAndUnknownEmailGiveTheSameAnswer() throws Exception {
        login(EMAIL, "wrong").andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Wrong email or password"));
        login("nobody@example.com", PASSWORD).andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("Wrong email or password"));
    }

    @Test
    void emptyLoginReturns400WithBothFields() throws Exception {
        login("", "")
            .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors", hasSize(2)));
    }

    @Test
    void ownerAddressesNeedAToken() throws Exception {
        mockMvc.perform(get("/api/admin/anything"))
            .andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.status").value(401))
            .andExpect(jsonPath("$.detail").value("Please log in again"));
    }

    @Test
    void validTokenOpensOwnerAddresses() throws Exception {
        String token = authService.createToken(EMAIL).token();

        // 404 means we got past the login check. No owner address exists yet
        mockMvc.perform(get("/api/admin/anything").header("Authorization", "Bearer " + token))
            .andExpect(status().isNotFound());
    }

    @Test
    void changedTokenIsRefused() throws Exception {
        String token = authService.createToken(EMAIL).token();
        String[] parts = token.split("\\."); // a token is header.claims.signature
        String fakeToken = parts[0] + "." + parts[1] + ".fake-signature";

        mockMvc.perform(
            get("/api/admin/anything").header("Authorization", "Bearer " + fakeToken)
        ).andExpect(status().isUnauthorized());
    }

    @Test
    void validTokenCanBeRenewed() throws Exception {
        renew(authService.createToken(EMAIL).token()).andExpect(status().isOk())
            .andExpect(jsonPath("$.token").isNotEmpty());
    }

    @Test
    void expiredTokenCannotBeRenewed() throws Exception {
        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
            .subject(EMAIL)
            .issuedAt(now.minus(Duration.ofHours(2)))
            .expiresAt(now.minus(Duration.ofHours(1)))
            .build();
        String expiredToken = jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

        renew(expiredToken).andExpect(status().isUnauthorized())
            .andExpect(jsonPath("$.detail").value("Please log in again"));
    }

    private ResultActions login(String email, String password) throws Exception {
        String json = """
            { "email": "%s", "password": "%s" }
            """.formatted(email, password);
        return mockMvc.perform(
                post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content(json)
        );
    }

    private ResultActions renew(String token) throws Exception {
        return mockMvc.perform(post("/api/auth/renew").header("Authorization", "Bearer " + token));
    }
}
