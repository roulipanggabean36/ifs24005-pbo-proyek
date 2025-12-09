package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class UserRequestTests {

    @Test
    @DisplayName("Memastikan UserRequest dapat menyimpan data Registrasi")
    void testUserRequestFullData() {
        // ARRANGE
        String username = "Owner A";
        String email = "owner@pet.com";
        String password = "securepass";
        
        // ACT (Pakai Setter karena Constructor berparameter tidak ada)
        UserRequest request = new UserRequest();
        request.setUsername(username);
        request.setEmail(email);
        request.setPassword(password);

        // ASSERT
        assertNotNull(request);
        assertEquals(username, request.getUsername()); // FIX: getUsername()
        assertEquals(email, request.getEmail());
        assertEquals(password, request.getPassword());
    }
    
    @Test
    @DisplayName("Memastikan setter dan getter UserRequest berfungsi")
    void testUserRequestSettersAndGetters() {
        // ARRANGE
        UserRequest request = new UserRequest();
        
        // ACT
        request.setUsername("New Name"); // FIX: setUsername()
        request.setEmail("new@mail.com");
        request.setPassword("newpass");

        // ASSERT
        assertEquals("New Name", request.getUsername()); // FIX: getUsername()
        assertEquals("new@mail.com", request.getEmail());
        assertEquals("newpass", request.getPassword());
    }
}