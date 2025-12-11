package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegisterFormTest {

    @Test
    void testGetterSetter() {
        RegisterForm form = new RegisterForm();
        
        form.setName("Budi Santoso");
        form.setEmail("budi@mail.com");
        form.setPassword("passwordKu");

        assertEquals("Budi Santoso", form.getName());
        assertEquals("budi@mail.com", form.getEmail());
        assertEquals("passwordKu", form.getPassword());
    }
}