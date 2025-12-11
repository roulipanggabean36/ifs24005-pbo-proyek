package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    // Mencari user berdasarkan email
    Optional<User> findByEmail(String email);
}