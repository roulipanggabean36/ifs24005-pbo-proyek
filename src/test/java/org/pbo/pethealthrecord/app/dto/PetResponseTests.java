package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

public class PetResponseTests {

    @Test
    @DisplayName("Memastikan PetResponse dapat memegang semua atribut dan list HealthRecord")
    void testPetResponseAttributesAndList() {
        // ARRANGE
        UUID petId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        
        PetResponse response = new PetResponse();
        
        // ACT
        // Method-method ini sekarang tersedia berkat anotasi @Data di PetResponse.java
        response.setId(petId);
        response.setName("Lulu");
        response.setImageUrl("/path/to/lulu.jpg");
        response.setCreatedAt(now);
        
        // Set list relasi (Fitur 7)
        // Menggunakan ArrayList kosong untuk simulasi
        response.setHealthRecords(new ArrayList<>()); 

        // ASSERT
        assertEquals(petId, response.getId());
        assertEquals("Lulu", response.getName());
        assertEquals("/path/to/lulu.jpg", response.getImageUrl()); // Tambahan assert
        assertEquals(now, response.getCreatedAt());                // Tambahan assert
        
        assertNotNull(response.getHealthRecords());
        assertTrue(response.getHealthRecords().isEmpty());
    }
}