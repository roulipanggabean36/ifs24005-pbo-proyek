package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.UUID;

public class PetTests {

    @Test
    @DisplayName("Memastikan semua atribut Pet (termasuk 4 wajib) dapat diatur dan diambil")
    void testPetEntityAttributes() {
        // ARRANGE
        UUID petId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        
        // PERBAIKAN DI SINI:
        // Ubah dari LocalDate menjadi String agar sesuai dengan definisi di Pet.java
        String dob = "2023-05-10"; 
        
        Pet pet = new Pet();

        // ACT
        pet.setId(petId);
        pet.setUserId(userId);
        pet.setCreatedAt(now);
        pet.setUpdatedAt(now);
        pet.setName("Maximus");
        pet.setSpecies("Cat");
        pet.setBreed("Siamese");
        
        // Sekarang method ini menerima String, jadi tidak error lagi
        pet.setDateOfBirth(dob); 
        
        pet.setImageUrl("/img/max.jpg");
        pet.setGender("Female");

        // ASSERT
        assertEquals(petId, pet.getId());
        assertEquals(userId, pet.getUserId());
        assertEquals(now, pet.getCreatedAt());
        assertEquals("Maximus", pet.getName());
        assertEquals(dob, pet.getDateOfBirth());
        assertEquals("/img/max.jpg", pet.getImageUrl());
    }
}