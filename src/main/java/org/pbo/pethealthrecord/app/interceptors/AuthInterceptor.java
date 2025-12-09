package org.pbo.pethealthrecord.app.interceptors;

import org.pbo.pethealthrecord.app.configs.AuthContext;
import org.pbo.pethealthrecord.app.services.AuthService;
import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final AuthService authService;

    // Constructor Injection
    public AuthInterceptor(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        
        // 1. Lewati request untuk OPTIONS (CORS pre-flight check)
        if (request.getMethod().equals("OPTIONS")) {
            return true;
        }

        // 2. Ambil Header Authorization
        String authHeader = request.getHeader("Authorization");
        System.out.println(">>> [Interceptor] Cek Token: " + authHeader); // Debugging di Terminal

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println(">>> [Interceptor] Gagal: Header kosong atau format salah");
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header");
            return false;
        }

        // 3. Ambil Token Murni & Validasi
        try {
            String token = authHeader.substring(7); // Hapus kata "Bearer "
            AuthToken authToken = authService.validateToken(token);

            if (authToken != null) {
                // Token Valid! Simpan ID User untuk sesi ini
                AuthContext.setUserId(authToken.getUserId());
                System.out.println(">>> [Interceptor] Sukses! User ID: " + authToken.getUserId());
                return true; 
            }
        } catch (Exception e) {
            System.out.println(">>> [Interceptor] Error Validasi: " + e.getMessage());
        }

        // Jika sampai sini, berarti gagal
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token invalid or expired");
        return false;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        AuthContext.clear();
    }
}