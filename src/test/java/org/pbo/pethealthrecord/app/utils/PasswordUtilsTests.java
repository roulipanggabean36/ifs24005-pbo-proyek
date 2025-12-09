package org.pbo.pethealthrecord.app.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class PasswordUtilsTests {

    @Test
    @DisplayName("Hash password harus menghasilkan string yang berbeda")
    void testHashPassword() {
        String raw = "password123";
        String hashed = PasswordUtils.hashPassword(raw);
        
        assertFalse(hashed.equals(raw));
    }

    @Test
    @DisplayName("Verifikasi password valid")
    void testCheckPasswordValid() {
        String raw = "password123";
        String hashed = PasswordUtils.hashPassword(raw);
        
        // FIX: Gunakan checkPassword, bukan verifyPassword
        assertTrue(PasswordUtils.checkPassword(raw, hashed));
    }

    @Test
    @DisplayName("Verifikasi password invalid")
    void testCheckPasswordInvalid() {
        String raw = "password123";
        String hashed = PasswordUtils.hashPassword(raw);
        
        // FIX: Gunakan checkPassword, bukan verifyPassword
        assertFalse(PasswordUtils.checkPassword("wrongpass", hashed));
    }
}