package org.pbo.pethealthrecord.app.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PetHealthFormTest {

    @Test
    void testGetterSetter() {
        PetHealthForm form = new PetHealthForm();
        
        // Set data
        form.setPetName("Momo");
        form.setPetType("Kucing");
        form.setWeight(4.5);
        form.setDiagnosis("Sehat");
        form.setTreatment("Vaksin");

        // Cek data (Assert)
        assertEquals("Momo", form.getPetName());
        assertEquals("Kucing", form.getPetType());
        assertEquals(4.5, form.getWeight());
        assertEquals("Sehat", form.getDiagnosis());
        assertEquals("Vaksin", form.getTreatment());
        
        // Cek awal image harus null (karena belum diupload)
        assertNull(form.getImage());
    }
}