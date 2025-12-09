// src/test/java/org/delcom/app/dto/AuthResponseTests.java

package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.UUID;

public class AuthResponseTests {

    @Test
    @DisplayName("Memastikan AuthResponse dapat memegang data token dan userId")
    void testAuthResponseFullConstructor() {
        // ARRANGE
        String userId = UUID.randomUUID().toString();
        String token = "unique_session_token_xyz";
        String message = "Login Berhasil!";
        
        // ACT
        AuthResponse response = new AuthResponse(userId, token, message);

        // ASSERT
        assertNotNull(response);
        assertEquals(userId, response.getUserId());
        assertEquals(token, response.getToken());
        assertEquals(message, response.getMessage());
    }
}