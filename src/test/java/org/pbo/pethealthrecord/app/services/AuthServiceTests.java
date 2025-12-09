package org.pbo.pethealthrecord.app.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.repositories.AuthTokenRepository;
import org.pbo.pethealthrecord.app.repositories.UserRepository;

@ExtendWith(MockitoExtension.class)
public class AuthServiceTests {

    @Mock private UserRepository userRepository;
    @Mock private AuthTokenRepository authTokenRepository;
    @InjectMocks private AuthService authService;
    
    private final UUID USER_ID = UUID.randomUUID();
    private final User mockUser = new User();

    @BeforeEach
    void setup() {
        mockUser.setId(USER_ID);
        mockUser.setEmail("test@mail.com");
    }

    @Test
    @DisplayName("Validasi Token: Sukses mengembalikan AuthToken")
    void testValidateToken_Success() {
        AuthToken token = new AuthToken();
        token.setUserId(USER_ID);
        // PERBAIKAN: Set expiresAt agar tidak null saat divalidasi
        token.setExpiresAt(LocalDateTime.now().plusHours(1)); 
        
        when(authTokenRepository.findByToken("valid_token")).thenReturn(Optional.of(token));
        
        AuthToken result = authService.validateToken("valid_token");
        
        assertNotNull(result);
        assertEquals(USER_ID, result.getUserId());
    }
    
    @Test
    @DisplayName("Validasi Token: Gagal karena token tidak ditemukan (401)")
    void testValidateToken_Failure_NotFound() {
        when(authTokenRepository.findByToken("invalid_token")).thenReturn(Optional.empty());
        
        assertThrows(RuntimeException.class, () -> authService.validateToken("invalid_token"));
    }
}