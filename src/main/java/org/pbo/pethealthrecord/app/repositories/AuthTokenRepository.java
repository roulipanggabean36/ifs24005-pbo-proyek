package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.AuthToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuthTokenRepository extends JpaRepository<AuthToken, UUID> {
    // Mencari data token berdasarkan string token-nya
    Optional<AuthToken> findByToken(String token);
}