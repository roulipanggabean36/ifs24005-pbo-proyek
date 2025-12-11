package org.pbo.pethealthrecord.app.views;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthViewTests {

    @Test
    void testConstants() {
        // Harus sesuai dengan nama file HTML di templates
        assertEquals("login", AuthView.LOGIN);
        assertEquals("register", AuthView.REGISTER);
    }
}