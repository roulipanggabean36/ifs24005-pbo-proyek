package org.pbo.pethealthrecord.app.interceptors;

import org.pbo.pethealthrecord.app.configs.AuthContext;
import org.pbo.pethealthrecord.app.services.AuthService;
import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.lenient; // PENTING
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
public class AuthInterceptorTests {

    @Mock private AuthService authService;
    @InjectMocks private AuthInterceptor authInterceptor;
    
    private final UUID USER_ID = UUID.randomUUID();
    private final String VALID_TOKEN = "valid_pet_token";
    private final String AUTH_HEADER = "Bearer " + VALID_TOKEN;

    @Test
    @DisplayName("preHandle: Sukses memproses token")
    void testPreHandle_Success() throws Exception {
        HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        AuthToken mockAuthToken = new AuthToken();
        mockAuthToken.setUserId(USER_ID);

        // PERBAIKAN: Gunakan lenient() agar tidak error UnnecessaryStubbing
        lenient().when(request.getMethod()).thenReturn("GET");
        lenient().when(request.getRequestURI()).thenReturn("/api/pets");
        
        when(request.getHeader("Authorization")).thenReturn(AUTH_HEADER);
        when(authService.validateToken(VALID_TOKEN)).thenReturn(mockAuthToken);

        try (MockedStatic<AuthContext> mockedAuthContext = Mockito.mockStatic(AuthContext.class)) {
            boolean result = authInterceptor.preHandle(request, response, null);

            assertTrue(result);
            verify(authService, times(1)).validateToken(VALID_TOKEN); 
            mockedAuthContext.verify(() -> AuthContext.setUserId(USER_ID), times(1)); 
        }
    }

    @Test
    @DisplayName("preHandle: Gagal karena Header Authorization hilang")
    void testPreHandle_Failure_MissingHeader() throws Exception {
        HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
        HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
        
        // PERBAIKAN: Gunakan lenient()
        lenient().when(request.getMethod()).thenReturn("GET");
        lenient().when(request.getRequestURI()).thenReturn("/api/pets");
        
        when(request.getHeader("Authorization")).thenReturn(null);

        boolean result = authInterceptor.preHandle(request, response, null);

        assertFalse(result);
        verify(response).sendError(eq(HttpServletResponse.SC_UNAUTHORIZED), any(String.class));
    }
}