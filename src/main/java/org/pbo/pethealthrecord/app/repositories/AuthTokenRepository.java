package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface AuthTokenRepository extends JpaRepository<AuthToken, UUID> {
    Optional<AuthToken> findByToken(String token);
    
    // Method ini WAJIB ada untuk menghapus token lama saat login
    void deleteByUserId(UUID userId);
}