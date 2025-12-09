package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class HealthRecordTests {

    @Test
    @DisplayName("HealthRecord Entity should store and retrieve values correctly")
    void testHealthRecordEntity() {
        HealthRecord record = new HealthRecord();
        UUID id = UUID.randomUUID();
        
        // Setup Dummy Pet
        Pet pet = new Pet();
        pet.setId(UUID.randomUUID());

        record.setId(id);
        // PERBAIKAN: Gunakan setPet, bukan setPetId
        record.setPet(pet);
        
        record.setRecordDate(LocalDate.of(2023, 10, 10));
        record.setWeight(5.5);
        record.setDiagnosis("Flu");
        record.setTreatment("Rest");
        record.setNotes("Drink water");
        
        // Test Getter Helper
        assertEquals(id, record.getId());
        assertEquals(pet.getId(), record.getPetId()); // Helper method di Entity
        assertEquals(LocalDate.of(2023, 10, 10), record.getRecordDate());
        assertEquals(5.5, record.getWeight());
    }
}