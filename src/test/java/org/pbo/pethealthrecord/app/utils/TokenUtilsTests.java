package org.pbo.pethealthrecord.app.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TokenUtilsTests {

    @Test
    @DisplayName("Memastikan generateToken menghasilkan string unik")
    void testGenerateToken_Uniqueness() {
        // ARRANGE
        // Kita instansiasi manual karena ini Unit Test sederhana (bukan Integration Test)
        TokenUtils tokenUtils = new TokenUtils(); 
        String username = "testUser";

        // ACT
        // PERBAIKAN 1: Masukkan parameter 'username' sesuai perubahan di TokenUtils
        String token1 = tokenUtils.generateToken(username);
        String token2 = tokenUtils.generateToken(username);
        
        // ASSERT
        assertNotNull(token1);
        
        // PERBAIKAN 2: Hapus cek panjang 32, ganti dengan memastikan tidak kosong
        // (Karena Base64 panjangnya bervariasi tergantung panjang username)
        assertTrue(token1.length() > 10, "Token harus memiliki panjang yang wajar");
        
        // Pastikan token unik (karena ada UUID random di dalamnya)
        assertNotEquals(token1, token2, "Dua token yang dihasilkan harus unik meskipun username sama.");
    }
}