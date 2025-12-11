package org.pbo.pethealthrecord.app.utils;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TokenUtilsTests {

    @Test
    void testGenerateToken() {
        String token = TokenUtils.generateToken();
        
        // Pastikan tidak null dan tidak kosong
        assertNotNull(token);
        assertFalse(token.isEmpty());
    }
}