package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PetRequestTests {

    @Test
    @DisplayName("Memastikan setter dan getter PetRequest berfungsi dengan benar")
    void testPetRequestSettersAndGetters() {
        // ARRANGE
        PetRequest request = new PetRequest();
        
        // ACT
        request.setName("Buddy");
        request.setSpecies("Dog");
        request.setBreed("Golden Retriever");
        request.setGender("Male");
        
        // PERBAIKAN: Ubah 'setDateOfBirth' menjadi 'setBirthDate'
        request.setBirthDate("2022-01-15");

        // ASSERT
        assertEquals("Buddy", request.getName());
        assertEquals("Dog", request.getSpecies());
        assertEquals("Golden Retriever", request.getBreed());
        assertEquals("Male", request.getGender());
        
        // PERBAIKAN: Ubah 'getDateOfBirth' menjadi 'getBirthDate'
        assertEquals("2022-01-15", request.getBirthDate());
    }
}