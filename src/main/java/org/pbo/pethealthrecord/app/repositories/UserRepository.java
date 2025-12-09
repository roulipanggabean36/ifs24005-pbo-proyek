package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    // Method ini WAJIB ada agar AuthService tidak error
    Optional<User> findByUsername(String username);
}