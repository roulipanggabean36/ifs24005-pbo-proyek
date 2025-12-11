package org.pbo.pethealthrecord.app.interceptors;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.services.AuthTokenService;
import org.pbo.pethealthrecord.app.utils.ConstUtil;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthInterceptorTests {

    @Mock
    private AuthTokenService authService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private Object handler;

    @InjectMocks
    private AuthInterceptor authInterceptor;

    // 1. Test jika tidak ada cookie sama sekali (request.getCookies() == null)
    @Test
    void preHandle_WhenNoCookies_ShouldRedirect() throws Exception {
        // Simulasi request tidak membawa cookie
        when(request.getCookies()).thenReturn(null);

        boolean result = authInterceptor.preHandle(request, response, handler);

        // Harapan: Return false (ditolak) dan Redirect ke /login
        assertFalse(result);
        verify(response).sendRedirect("/login");
    }

    // 2. Test jika ada cookie, tapi NAMANYA bukan AUTH_COOKIE_NAME
    @Test
    void preHandle_WhenCookiesExistButWrongName_ShouldRedirect() throws Exception {
        // Simulasi cookie acak
        Cookie[] cookies = { new Cookie("random_cookie", "123") };
        when(request.getCookies()).thenReturn(cookies);

        boolean result = authInterceptor.preHandle(request, response, handler);

        // Token tetap null karena filter stream tidak menemukan nama yg cocok
        assertFalse(result);
        verify(response).sendRedirect("/login");
    }

    // 3. Test jika Cookie Auth ada, TAPI token tidak valid di Database
    @Test
    void preHandle_WhenTokenInvalid_ShouldRedirect() throws Exception {
        String invalidToken = "token-palsu";
        Cookie[] cookies = { new Cookie(ConstUtil.AUTH_COOKIE_NAME, invalidToken) };
        
        when(request.getCookies()).thenReturn(cookies);
        // Simulasi service: Token tidak ditemukan user-nya
        when(authService.getUserByToken(invalidToken)).thenReturn(null);

        boolean result = authInterceptor.preHandle(request, response, handler);

        assertFalse(result);
        verify(response).sendRedirect("/login");
    }

    // 4. Test Happy Path: Cookie Ada & Token Valid
    @Test
    void preHandle_WhenTokenValid_ShouldAllow() throws Exception {
        String validToken = "token-asli";
        Cookie[] cookies = { new Cookie(ConstUtil.AUTH_COOKIE_NAME, validToken) };
        
        when(request.getCookies()).thenReturn(cookies);
        // Simulasi service: User ditemukan
        when(authService.getUserByToken(validToken)).thenReturn(new User());

        boolean result = authInterceptor.preHandle(request, response, handler);

        // Harapan: Return true (Lanjut ke controller) dan TIDAK redirect
        assertTrue(result);
        verify(response, never()).sendRedirect(anyString());
    }
}