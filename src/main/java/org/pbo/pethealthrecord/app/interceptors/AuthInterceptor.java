package org.pbo.pethealthrecord.app.interceptors;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.pbo.pethealthrecord.app.services.AuthTokenService;
import org.pbo.pethealthrecord.app.utils.ConstUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private AuthTokenService authService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = null;
        
        // Cek apakah ada cookie
        if (request.getCookies() != null) {
            token = Arrays.stream(request.getCookies())
                    .filter(c -> ConstUtil.AUTH_COOKIE_NAME.equals(c.getName()))
                    .map(Cookie::getValue)
                    .findFirst()
                    .orElse(null);
        }

        // Validasi token ke database
        if (token != null && authService.getUserByToken(token) != null) {
            return true; // Lanjut ke Controller
        }

        // Kalau tidak valid, tendang ke login
        response.sendRedirect("/login");
        return false;
    }
}