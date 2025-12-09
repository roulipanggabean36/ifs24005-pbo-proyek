package org.pbo.pethealthrecord.app.services;

import org.pbo.pethealthrecord.app.dto.AuthResponse;
import org.pbo.pethealthrecord.app.dto.UserRequest;
import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.pbo.pethealthrecord.app.entities.User;
import org.pbo.pethealthrecord.app.repositories.AuthTokenRepository;
import org.pbo.pethealthrecord.app.repositories.UserRepository;
import org.pbo.pethealthrecord.app.utils.PasswordUtils;
import org.pbo.pethealthrecord.app.utils.TokenUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthTokenRepository authTokenRepository;

    @Autowired
    private TokenUtils tokenUtils;

    // --- REGISTER (DENGAN AUTO-LOGIN) ---
    @Transactional
    public AuthResponse register(UserRequest request) {
        // Cek apakah username sudah ada (sekarang kolomnya sudah dibuat oleh DatabaseFixer)
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username sudah terdaftar!");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(PasswordUtils.hashPassword(request.getPassword()));
        
        userRepository.save(user);

        // --- GENERATE TOKEN LANGSUNG ---
        String tokenString = tokenUtils.generateToken(user.getUsername());

        AuthToken authToken = new AuthToken();
        authToken.setUserId(user.getId());
        authToken.setToken(tokenString);
        authToken.setExpiresAt(LocalDateTime.now().plusHours(1));
        
        authTokenRepository.save(authToken);

        // Kembalikan token agar frontend bisa langsung login
        return new AuthResponse(user.getId().toString(), tokenString, "Registrasi Berhasil & Auto Login");
    }

    // --- LOGIN ---
    @Transactional
    public AuthResponse login(UserRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Username tidak ditemukan"));

        if (!PasswordUtils.checkPassword(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Password salah");
        }

        String tokenString = tokenUtils.generateToken(user.getUsername());

        authTokenRepository.deleteByUserId(user.getId());

        AuthToken authToken = new AuthToken();
        authToken.setUserId(user.getId());
        authToken.setToken(tokenString);
        authToken.setExpiresAt(LocalDateTime.now().plusHours(1)); 
        
        authTokenRepository.save(authToken);

        return new AuthResponse(user.getId().toString(), tokenString, "Login Berhasil");
    }

    public AuthToken validateToken(String token) {
        AuthToken authToken = authTokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Token tidak valid atau tidak ditemukan"));

        if (authToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            authTokenRepository.delete(authToken);
            throw new RuntimeException("Token sudah kadaluarsa");
        }

        return authToken;
    }
}