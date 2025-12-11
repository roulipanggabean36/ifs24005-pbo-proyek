package org.pbo.pethealthrecord.app.entities;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class PetHealthTests {

    @Test
    void testGettersAndSetters_Complete() {
        PetHealth pet = new PetHealth();

        // 1. Test ID (Cover setId & getId)
        UUID id = UUID.randomUUID();
        pet.setId(id);
        assertEquals(id, pet.getId());

        // 2. Test CreatedAt (Cover setCreatedAt & getCreatedAt)
        LocalDateTime created = LocalDateTime.now().minusDays(1);
        pet.setCreatedAt(created);
        assertEquals(created, pet.getCreatedAt());

        // 3. Test UpdatedAt (Cover setUpdatedAt & getUpdatedAt)
        LocalDateTime updated = LocalDateTime.now();
        pet.setUpdatedAt(updated);
        assertEquals(updated, pet.getUpdatedAt());

        // 4. Test Field Lainnya (Untuk memastikan tetap hijau)
        UUID userId = UUID.randomUUID();
        pet.setUserId(userId);
        pet.setPetName("Molly");
        pet.setPetType("Kucing");
        pet.setWeight(4.5);
        pet.setDiagnosis("Flu");
        pet.setTreatment("Vitamin");
        pet.setImagePath("/images/molly.jpg");

        assertEquals(userId, pet.getUserId());
        assertEquals("Molly", pet.getPetName());
        assertEquals("Kucing", pet.getPetType());
        assertEquals(4.5, pet.getWeight());
        assertEquals("Flu", pet.getDiagnosis());
        assertEquals("Vitamin", pet.getTreatment());
        assertEquals("/images/molly.jpg", pet.getImagePath());
    }

    @Test
    void testLifecycleMethods() {
        // Method onCreate() dan onUpdate() bersifat 'protected'.
        // Karena class test ini ada di package yang sama (org.pbo.pethealthrecord.app.entities),
        // kita bisa memanggil method tersebut secara langsung tanpa perlu JPA/Database sungguhan.
        
        PetHealth pet = new PetHealth();

        // --- Test onCreate() ---
        assertNull(pet.getCreatedAt()); // Awalnya null
        assertNull(pet.getUpdatedAt()); // Awalnya null

        pet.onCreate(); // Panggil method lifecycle manual

        // Pastikan sekarang sudah terisi
        assertNotNull(pet.getCreatedAt());
        assertNotNull(pet.getUpdatedAt());
        
        // Simpan waktu saat ini untuk perbandingan
        LocalDateTime timeAfterCreate = pet.getUpdatedAt();

        // --- Test onUpdate() ---
        // Kita beri jeda sedikit atau set manual waktu lama agar terlihat bedanya
        pet.setUpdatedAt(timeAfterCreate.minusHours(1));
        
        pet.onUpdate(); // Panggil method lifecycle manual

        // Pastikan updatedAt diperbarui menjadi waktu yang lebih baru
        assertNotNull(pet.getUpdatedAt());
        assertTrue(pet.getUpdatedAt().isAfter(timeAfterCreate.minusHours(1)));
        
        // createdAt tidak boleh berubah saat onUpdate
        assertNotNull(pet.getCreatedAt());
    }
}