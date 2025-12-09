package org.pbo.pethealthrecord.app.views;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.pbo.pethealthrecord.app.entities.HealthRecord;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PetViewTests {

    private final PetView petView = new PetView();

    @Test
    @DisplayName("formatChartData should return list of maps with date and weight")
    void testFormatChartData_ReturnsHealthRecords() {
        // PERBAIKAN: Gunakan Entity HealthRecord, bukan DTO Response
        HealthRecord r1 = new HealthRecord();
        r1.setRecordDate(LocalDate.of(2023, 1, 1));
        r1.setWeight(5.0);
        r1.setDiagnosis("OK");

        List<HealthRecord> records = Arrays.asList(r1);

        List<Map<String, Object>> result = petView.formatChartData(records);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("2023-01-01", result.get(0).get("date"));
        assertEquals(5.0, result.get(0).get("weight"));
    }
    
    // HAPUS test formatPetList() jika method tersebut sudah tidak ada di PetView.java
}