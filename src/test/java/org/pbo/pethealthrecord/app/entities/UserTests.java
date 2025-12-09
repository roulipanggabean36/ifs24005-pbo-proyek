package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.UUID;

public class UserTests {

    @Test
    @DisplayName("Memastikan atribut User dapat diatur")
    void testUserEntityAttributes() {
        // ARRANGE
        UUID id = UUID.randomUUID();
        String username = "testuser";
        String email = "test@example.com";
        String password = "hashedpassword";
        
        User user = new User();

        // ACT
        user.setId(id);
        user.setUsername(username); // FIX: setUsername, bukan setName
        user.setEmail(email);
        user.setPassword(password);
        
        // Hapus setCreatedAt/UpdatedAt jika entity User memang belum memilikinya
        // user.setCreatedAt(...); 

        // ASSERT
        assertEquals(id, user.getId());
        assertEquals(username, user.getUsername()); // FIX: getUsername, bukan getName
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
    }
}