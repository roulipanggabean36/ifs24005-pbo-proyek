// src/test/java/org/delcom/app/views/AuthViewTests.java

package org.pbo.pethealthrecord.app.views;

import org.pbo.pethealthrecord.app.dto.AuthResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class AuthViewTests {

    private final AuthView authView = new AuthView();

    @Test
    @DisplayName("Memastikan formatAuthResponse tidak mengubah AuthResponse API")
    void testFormatAuthResponse_ReturnsUnchanged() {
        // ARRANGE
        AuthResponse rawResponse = new AuthResponse("user-id-123", "token-xyz", "Login Sukses!");
        
        // ACT
        AuthResponse formattedResponse = authView.formatAuthResponse(rawResponse);

        // ASSERT
        assertNotNull(formattedResponse);
        assertEquals("token-xyz", formattedResponse.getToken());
        assertEquals("Login Sukses!", formattedResponse.getMessage());
    }
}