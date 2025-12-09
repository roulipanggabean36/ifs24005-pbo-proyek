package org.pbo.pethealthrecord.app.repositories;

import org.pbo.pethealthrecord.app.entities.HealthRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface HealthRecordRepository extends JpaRepository<HealthRecord, UUID> {
    
    // Method untuk kebutuhan Chart di PetController
    List<HealthRecord> findByPetId(UUID petId);

    // Method untuk kebutuhan HealthRecordService (Sesuai Error Log)
    List<HealthRecord> findAllByPetIdOrderByRecordDateAsc(UUID petId);
}