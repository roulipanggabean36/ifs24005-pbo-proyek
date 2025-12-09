package org.pbo.pethealthrecord.app.controllers;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.pbo.pethealthrecord.app.services.HealthRecordService;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class HealthRecordControllerTests {

    @Mock
    private HealthRecordService recordService;

    @InjectMocks
    private HealthRecordController controller;

    @Test
    void testGetWeightChart() {
        UUID petId = UUID.randomUUID();
        Map<String, Object> chartData = new HashMap<>();
        chartData.put("labels", "dummy");

        // Mock return value
        when(recordService.getWeightChartData(petId)).thenReturn(chartData);

        // Execute controller method
        ResponseEntity<Map<String, Object>> response = controller.getWeightChart(petId);

        // PERBAIKAN DI SINI:
        // Di Spring Boot 3+, getStatusCodeValue() dihapus.
        // Gunakan getStatusCode().value() sebagai gantinya.
        assertEquals(200, response.getStatusCode().value());
        
        assertEquals(chartData, response.getBody());
    }
}