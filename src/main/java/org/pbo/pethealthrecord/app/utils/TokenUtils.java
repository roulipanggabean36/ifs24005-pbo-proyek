package org.pbo.pethealthrecord.app.utils;

import org.springframework.stereotype.Component;
import java.util.UUID;
import java.util.Base64;

@Component
public class TokenUtils {

    // PERBAIKAN: Menambahkan parameter username agar sesuai panggilan di AuthService
    public String generateToken(String username) {
        // Contoh sederhana: Menggabungkan UUID dengan Username yang di-encode
        // Di aplikasi nyata, gunakan library JWT (JJKT/Auth0)
        String rawToken = UUID.randomUUID().toString() + ":" + username;
        return Base64.getEncoder().encodeToString(rawToken.getBytes());
    }
    
    public String validateTokenAndGetUsername(String token) {
        try {
            byte[] decoded = Base64.getDecoder().decode(token);
            String raw = new String(decoded);
            return raw.split(":")[1]; // Mengambil username dari token
        } catch (Exception e) {
            return null;
        }
    }
}