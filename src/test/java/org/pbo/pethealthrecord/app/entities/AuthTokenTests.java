package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.UUID;

public class AuthTokenTests {

    @Test
    @DisplayName("Memastikan atribut AuthToken (token, userId) dapat diatur")
    void testAuthTokenEntityAttributes() {
        // ARRANGE
        UUID id = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        String tokenString = "random_token_string";
        LocalDateTime now = LocalDateTime.now();
        
        AuthToken token = new AuthToken();

        // ACT
        token.setId(id);
        token.setUserId(userId);
        token.setToken(tokenString);
        
        // FIX: Menggunakan setExpiresAt (sesuai field entity)
        token.setExpiresAt(now); 

        // ASSERT
        assertEquals(id, token.getId());
        assertEquals(userId, token.getUserId());
        assertEquals(tokenString, token.getToken());
        assertEquals(now, token.getExpiresAt()); // FIX: getExpiresAt()
    }
}