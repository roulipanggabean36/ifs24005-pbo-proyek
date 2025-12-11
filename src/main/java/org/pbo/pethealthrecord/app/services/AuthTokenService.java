package org.pbo.pethealthrecord.app.services;

import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.repositories.AuthTokenRepository;
import org.pbo.pethealthrecord.app.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class AuthTokenService {
    @Autowired private AuthTokenRepository tokenRepo;
    @Autowired private UserRepository userRepo;

    // Membuat token baru saat login
    public String createToken(UUID userId) {
        AuthToken token = new AuthToken();
        token.setUserId(userId);
        token.setToken(UUID.randomUUID().toString());
        tokenRepo.save(token);
        return token.getToken();
    }

    // Mengambil data User berdasarkan token
    public User getUserByToken(String tokenString) {
        if (tokenString == null || tokenString.isEmpty()) return null;
        
        return tokenRepo.findByToken(tokenString)
                .flatMap(t -> userRepo.findById(t.getUserId()))
                .orElse(null);
    }
}