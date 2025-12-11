package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserTests {

    @Test
    void testGettersAndSetters() {
        User user = new User();

        // 1. Test ID
        UUID id = UUID.randomUUID();
        user.setId(id);
        assertEquals(id, user.getId());

        // 2. Test Data String (Email, Name, Password)
        user.setEmail("budi@example.com");
        user.setName("Budi Santoso");
        user.setPassword("rahasia123");

        assertEquals("budi@example.com", user.getEmail());
        assertEquals("Budi Santoso", user.getName());
        assertEquals("rahasia123", user.getPassword());

        // 3. Test Tanggal (CreatedAt & UpdatedAt) -> INI YANG MERAH DI SCREENSHOT
        LocalDateTime now = LocalDateTime.now();
        
        user.setCreatedAt(now);
        assertEquals(now, user.getCreatedAt());

        user.setUpdatedAt(now);
        assertEquals(now, user.getUpdatedAt());
    }

    @Test
    void testLifecycleOnCreate() {
        // Method onCreate() bersifat protected.
        // Kita bisa memanggilnya langsung karena test ini ada di package yang sama.
        
        User user = new User();

        // Pastikan awalnya null
        assertNull(user.getCreatedAt());
        assertNull(user.getUpdatedAt());

        // Panggil method lifecycle manual -> INI UNTUK MENUTUP BARIS MERAH onCreate
        user.onCreate();

        // Pastikan sekarang sudah terisi waktu otomatis
        assertNotNull(user.getCreatedAt());
        assertNotNull(user.getUpdatedAt());
    }
}