package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class AuthTokenTests {

    @Test
    void testGettersAndSetters() {
        AuthToken authToken = new AuthToken();

        // 1. Test ID (Untuk menutup merah pada setId & getId)
        UUID id = UUID.randomUUID();
        authToken.setId(id);
        assertEquals(id, authToken.getId());

        // 2. Test CreatedAt (Untuk menutup merah pada setCreatedAt & getCreatedAt)
        LocalDateTime now = LocalDateTime.now();
        authToken.setCreatedAt(now);
        assertEquals(now, authToken.getCreatedAt());

        // 3. Test Field Lain (Untuk memastikan tetap 100%)
        UUID userId = UUID.randomUUID();
        String tokenStr = "dummy-token-123";

        authToken.setUserId(userId);
        authToken.setToken(tokenStr);

        assertEquals(userId, authToken.getUserId());
        assertEquals(tokenStr, authToken.getToken());
    }

    @Test
    void testLifecycleOnCreate() {
        // Method onCreate() bersifat protected.
        // Karena test ini berada di package yang sama, kita bisa memanggilnya langsung.
        
        AuthToken authToken = new AuthToken();

        // Pastikan awal null
        assertNull(authToken.getCreatedAt());

        // Panggil method lifecycle manual (Untuk menutup merah pada onCreate)
        authToken.onCreate();

        // Pastikan setelah dipanggil, createdAt terisi
        assertNotNull(authToken.getCreatedAt());
    }
}