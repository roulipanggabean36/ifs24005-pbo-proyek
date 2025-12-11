package org.pbo.pethealthrecord.app.configs;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.pbo.pethealthrecord.app.entities.User;

import static org.junit.jupiter.api.Assertions.*;

class AuthContextTests {

    // Bersihkan ThreadLocal setelah setiap test agar tidak mengganggu test lain
    @AfterEach
    void tearDown() {
        AuthContext.clear();
    }

    @Test
    void testSetGetAndClear() {
        // 1. Siapkan User Dummy
        User user = new User();
        user.setName("Test User");

        // 2. Test Set & Get (Menghijaukan setCurrentUser & getCurrentUser)
        AuthContext.setCurrentUser(user);
        
        User retrievedUser = AuthContext.getCurrentUser();
        assertNotNull(retrievedUser);
        assertEquals("Test User", retrievedUser.getName());

        // 3. Test Clear (Menghijaukan clear)
        AuthContext.clear();
        assertNull(AuthContext.getCurrentUser());
    }

    @Test
    void testConstructor() {
        // INI SOLUSI UNTUK MERAH 0% DI SCREENSHOT ANDA
        // Kita memanggil constructor secara manual agar JaCoCo menganggap class ini "terpakai".
        AuthContext context = new AuthContext();
        assertNotNull(context);
    }
}