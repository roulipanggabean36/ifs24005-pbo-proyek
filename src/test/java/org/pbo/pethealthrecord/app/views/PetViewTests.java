package org.pbo.pethealthrecord.app.views;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PetViewTests {

    @Test
    void testConstants() {
        // Harus sesuai dengan nama file HTML di templates
        assertEquals("pet-list", PetView.LIST);
        assertEquals("pet-form", PetView.FORM);
        assertEquals("pet-edit", PetView.EDIT);
    }
}