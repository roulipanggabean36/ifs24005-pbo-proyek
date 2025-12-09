// src/test/java/org/delcom/app/dto/HealthRecordRequestTests.java

package org.pbo.pethealthrecord.app.dto;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class HealthRecordRequestTests {

    @Test
    @DisplayName("Memastikan HealthRecordRequest dapat menyimpan semua data kunjungan")
    void testHealthRecordRequestSettersAndGetters() {
        // ARRANGE
        HealthRecordRequest request = new HealthRecordRequest();

        // ACT
        request.setRecordDate("2024-11-20");
        request.setVetName("Dr. Sarah");
        request.setWeight(15.5);
        request.setDescription("Routine Checkup: Flu shot given.");
        request.setNextAppointment("2025-01-20");

        // ASSERT
        assertEquals("2024-11-20", request.getRecordDate());
        assertEquals("Dr. Sarah", request.getVetName());
        assertEquals(15.5, request.getWeight());
        assertEquals("Routine Checkup: Flu shot given.", request.getDescription());
        assertEquals("2025-01-20", request.getNextAppointment());
    }
}