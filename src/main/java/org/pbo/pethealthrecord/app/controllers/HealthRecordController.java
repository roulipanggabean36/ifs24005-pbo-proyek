package org.pbo.pethealthrecord.app.controllers;

import org.pbo.pethealthrecord.app.dto.HealthRecordRequest;
import org.pbo.pethealthrecord.app.dto.HealthRecordResponse;
import org.pbo.pethealthrecord.app.services.HealthRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/pets/{petId}/records")
public class HealthRecordController {

    @Autowired
    private HealthRecordService recordService;

    @PostMapping
    public ResponseEntity<HealthRecordResponse> createRecord(
            @PathVariable UUID petId, 
            @RequestBody HealthRecordRequest request) {
        // PERBAIKAN: Sekarang Service menerima (UUID, Request)
        return ResponseEntity.ok(recordService.create(petId, request));
    }

    @GetMapping
    public ResponseEntity<List<HealthRecordResponse>> getRecords(@PathVariable UUID petId) {
        // Method ini sekarang sudah ada di Service
        return ResponseEntity.ok(recordService.findAllByPetId(petId));
    }

    @PutMapping("/{recordId}")
    public ResponseEntity<HealthRecordResponse> updateRecord(
            @PathVariable UUID petId,
            @PathVariable UUID recordId, 
            @RequestBody HealthRecordRequest request) {
        return ResponseEntity.ok(recordService.update(recordId, request));
    }

    @DeleteMapping("/{recordId}")
    public ResponseEntity<Void> deleteRecord(
            @PathVariable UUID petId,
            @PathVariable UUID recordId) {
        recordService.delete(recordId);
        return ResponseEntity.noContent().build();
    }
    
    // Endpoint tambahan untuk Chart khusus berat badan
    @GetMapping("/chart")
    public ResponseEntity<Map<String, Object>> getWeightChart(@PathVariable UUID petId) {
        return ResponseEntity.ok(recordService.getWeightChartData(petId));
    }
}