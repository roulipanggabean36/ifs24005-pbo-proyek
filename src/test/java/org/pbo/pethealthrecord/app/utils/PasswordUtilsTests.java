package org.pbo.pethealthrecord.app.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilsTests {

    @Test
    void testCheckPassword() {
        // Password sama
        assertTrue(PasswordUtils.checkPassword("rahasia", "rahasia"));
        
        // Password beda
        assertFalse(PasswordUtils.checkPassword("rahasia", "salah"));
        
        // Input null
        assertFalse(PasswordUtils.checkPassword(null, "rahasia"));
    }
}