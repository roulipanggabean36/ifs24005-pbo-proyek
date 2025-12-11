package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class LoginFormTest {

    @Test
    void testNoArgsConstructor() {
        LoginForm form = new LoginForm();
        assertNull(form.getEmail());
        assertNull(form.getPassword());
        
        form.setEmail("test@mail.com");
        form.setPassword("password");
        
        assertEquals("test@mail.com", form.getEmail());
        assertEquals("password", form.getPassword());
    }

    @Test
    void testAllArgsConstructor() {
        // INI YANG MEMPERBAIKI ERROR 0% DI GAMBAR ANDA
        LoginForm form = new LoginForm("test@mail.com", "password");
        
        assertEquals("test@mail.com", form.getEmail());
        assertEquals("password", form.getPassword());
    }
}