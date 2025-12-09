package org.pbo.pethealthrecord.app.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.entities.HealthRecord;
import org.pbo.pethealthrecord.app.repositories.HealthRecordRepository;

@ExtendWith(MockitoExtension.class)
public class HealthRecordServiceTests {

    @Mock
    private HealthRecordRepository recordRepository;

    @InjectMocks
    private HealthRecordService service;

    @Test
    @DisplayName("getWeightChartData should return Map with labels and data")
    void testGetWeightChartData() {
        UUID petId = UUID.randomUUID();
        HealthRecord r1 = new HealthRecord();
        r1.setRecordDate(LocalDate.of(2023, 1, 1));
        r1.setWeight(5.0);

        HealthRecord r2 = new HealthRecord();
        r2.setRecordDate(LocalDate.of(2023, 2, 1));
        r2.setWeight(6.0);

        when(recordRepository.findAllByPetIdOrderByRecordDateAsc(petId)).thenReturn(Arrays.asList(r1, r2));

        // PERBAIKAN: Return type adalah Map, bukan List<Map>
        Map<String, Object> result = service.getWeightChartData(petId);

        assertNotNull(result);
        List<String> labels = (List<String>) result.get("labels");
        List<Double> data = (List<Double>) result.get("data");

        assertEquals(2, labels.size());
        assertEquals("2023-01-01", labels.get(0));
        assertEquals(5.0, data.get(0));
    }
}