package org.pbo.pethealthrecord.app.services;

import org.pbo.pethealthrecord.app.dto.HealthRecordRequest;
import org.pbo.pethealthrecord.app.dto.HealthRecordResponse;
import org.pbo.pethealthrecord.app.entities.HealthRecord;
import org.pbo.pethealthrecord.app.entities.Pet;
import org.pbo.pethealthrecord.app.repositories.HealthRecordRepository;
import org.pbo.pethealthrecord.app.repositories.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class HealthRecordService {

    @Autowired
    private HealthRecordRepository recordRepository;

    @Autowired
    private PetRepository petRepository;

    // --- MAPPING HELPER ---
    private HealthRecordResponse toResponse(HealthRecord record) {
        if (record == null) return null;
        
        HealthRecordResponse response = new HealthRecordResponse();
        response.setId(record.getId());
        response.setPetId(record.getPetId());
        
        // Menggunakan setter yang menerima LocalDate (lihat DTO Response di atas)
        response.setRecordDate(record.getRecordDate());
        
        response.setWeight(record.getWeight());
        response.setDiagnosis(record.getDiagnosis());
        response.setTreatment(record.getTreatment());
        response.setNotes(record.getNotes());
        
        response.setVetName(record.getVetName());
        response.setDescription(record.getDescription());
        response.setNextAppointment(record.getNextAppointment());
        
        return response;
    }

    // --- CRUD ---

    // PERBAIKAN: Method signature disesuaikan dengan Controller (UUID + Request)
    public HealthRecordResponse create(UUID petId, HealthRecordRequest request) {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new RuntimeException("Pet not found with ID: " + petId));

        HealthRecord record = new HealthRecord();
        record.setPet(pet);
        
        // Parsing String ke LocalDate
        if (request.getRecordDate() != null) {
            record.setRecordDate(LocalDate.parse(request.getRecordDate()));
        }
        
        record.setWeight(request.getWeight());
        record.setDiagnosis(request.getDiagnosis());
        record.setTreatment(request.getTreatment());
        record.setNotes(request.getNotes());
        record.setVetName(request.getVetName());
        record.setDescription(request.getDescription());
        
        // Parsing String ke LocalDate
        if (request.getNextAppointment() != null && !request.getNextAppointment().isEmpty()) {
            record.setNextAppointment(LocalDate.parse(request.getNextAppointment()));
        }

        HealthRecord saved = recordRepository.save(record);
        return toResponse(saved);
    }

    // Method alias untuk findAllByPetId
    public List<HealthRecordResponse> findAllByPetId(UUID petId) {
        List<HealthRecord> records = recordRepository.findAllByPetIdOrderByRecordDateAsc(petId);
        return records.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public HealthRecordResponse update(UUID id, HealthRecordRequest request) {
        HealthRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        if (request.getRecordDate() != null) {
            record.setRecordDate(LocalDate.parse(request.getRecordDate()));
        }
        
        record.setWeight(request.getWeight());
        record.setDiagnosis(request.getDiagnosis());
        record.setTreatment(request.getTreatment());
        record.setNotes(request.getNotes());
        record.setVetName(request.getVetName());
        record.setDescription(request.getDescription());
        
        if (request.getNextAppointment() != null && !request.getNextAppointment().isEmpty()) {
            record.setNextAppointment(LocalDate.parse(request.getNextAppointment()));
        }

        HealthRecord updated = recordRepository.save(record);
        return toResponse(updated);
    }

    public void delete(UUID id) {
        if (!recordRepository.existsById(id)) {
            throw new RuntimeException("Record not found");
        }
        recordRepository.deleteById(id);
    }
    
    // PERBAIKAN: Menambahkan method untuk Chart yang hilang
    public Map<String, Object> getWeightChartData(UUID petId) {
        List<HealthRecord> records = recordRepository.findAllByPetIdOrderByRecordDateAsc(petId);
        
        List<String> labels = records.stream()
                .map(r -> r.getRecordDate().toString())
                .collect(Collectors.toList());
                
        List<Double> data = records.stream()
                .map(HealthRecord::getWeight)
                .collect(Collectors.toList());
                
        Map<String, Object> chartData = new HashMap<>();
        chartData.put("labels", labels);
        chartData.put("data", data);
        
        return chartData;
    }
}