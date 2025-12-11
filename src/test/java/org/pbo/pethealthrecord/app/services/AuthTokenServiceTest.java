package org.pbo.pethealthrecord.app.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.repositories.AuthTokenRepository;
import org.pbo.pethealthrecord.app.repositories.UserRepository;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthTokenServiceTest {

    @Mock
    private AuthTokenRepository tokenRepo;

    @Mock
    private UserRepository userRepo;

    @InjectMocks
    private AuthTokenService service;

    // --- TEST 1: createToken ---
    @Test
    void createToken_ShouldSaveAndReturnToken() {
        UUID userId = UUID.randomUUID();
        
        // Panggil service
        String tokenResult = service.createToken(userId);

        // Validasi
        assertNotNull(tokenResult);
        // Pastikan repo.save dipanggil 1 kali
        verify(tokenRepo, times(1)).save(any(AuthToken.class));
    }

    // --- TEST 2: getUserByToken - Input NULL (Branch Coverage) ---
    @Test
    void getUserByToken_WhenTokenIsNull_ShouldReturnNull() {
        User result = service.getUserByToken(null);
        
        assertNull(result);
        // Pastikan tidak lanjut panggil repo
        verify(tokenRepo, never()).findByToken(any());
    }

    // --- TEST 3: getUserByToken - Input EMPTY (Branch Coverage) ---
    @Test
    void getUserByToken_WhenTokenIsEmpty_ShouldReturnNull() {
        User result = service.getUserByToken("");
        
        assertNull(result);
        verify(tokenRepo, never()).findByToken(any());
    }

    // --- TEST 4: getUserByToken - Token Tidak Ada di DB ---
    @Test
    void getUserByToken_WhenTokenNotFound_ShouldReturnNull() {
        String tokenStr = "invalid-token";
        when(tokenRepo.findByToken(tokenStr)).thenReturn(Optional.empty());

        User result = service.getUserByToken(tokenStr);

        assertNull(result);
    }

    // --- TEST 5: getUserByToken - Token Ada, Tapi User Tidak Ada (Dangling Token) ---
    @Test
    void getUserByToken_WhenTokenFoundButUserMissing_ShouldReturnNull() {
        String tokenStr = "valid-token";
        UUID userId = UUID.randomUUID();
        
        AuthToken authToken = new AuthToken();
        authToken.setUserId(userId);

        // Mock Token Ketemu
        when(tokenRepo.findByToken(tokenStr)).thenReturn(Optional.of(authToken));
        // Tapi User Tidak Ketemu (Misal user sudah dihapus)
        when(userRepo.findById(userId)).thenReturn(Optional.empty());

        User result = service.getUserByToken(tokenStr);

        assertNull(result);
    }

    // --- TEST 6: getUserByToken - SUKSES (Happy Path) ---
    @Test
    void getUserByToken_WhenSuccess_ShouldReturnUser() {
        String tokenStr = "valid-token";
        UUID userId = UUID.randomUUID();
        
        AuthToken authToken = new AuthToken();
        authToken.setUserId(userId);
        
        User user = new User();
        user.setId(userId);
        user.setName("Test User");

        // Mock Token Ketemu & User Ketemu
        when(tokenRepo.findByToken(tokenStr)).thenReturn(Optional.of(authToken));
        when(userRepo.findById(userId)).thenReturn(Optional.of(user));

        User result = service.getUserByToken(tokenStr);

        assertNotNull(result);
        assertEquals(userId, result.getId());
        assertEquals("Test User", result.getName());
    }
}