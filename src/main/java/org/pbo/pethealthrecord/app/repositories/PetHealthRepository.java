package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.PetHealth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PetHealthRepository extends JpaRepository<PetHealth, UUID> {
    // Query khusus: Select * from pet_health where user_id = ?
    List<PetHealth> findByUserId(UUID userId);
}