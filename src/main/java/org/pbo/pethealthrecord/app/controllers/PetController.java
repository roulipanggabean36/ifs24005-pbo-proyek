package org.pbo.pethealthrecord.app.controllers;

import org.pbo.pethealthrecord.app.dto.PetRequest;
import org.pbo.pethealthrecord.app.dto.PetResponse;
import org.pbo.pethealthrecord.app.entities.HealthRecord;
import org.pbo.pethealthrecord.app.repositories.HealthRecordRepository;
import org.pbo.pethealthrecord.app.services.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pets")
public class PetController {

    @Autowired
    private PetService petService;

    // Tambahkan Repository ini untuk mengambil data Chart
    @Autowired
    private HealthRecordRepository healthRecordRepository;

    // --- 1. FITUR TAMBAH DATA (Point 2) ---
    @PostMapping
    public ResponseEntity<PetResponse> createPet(@RequestBody PetRequest request) {
        return ResponseEntity.ok(petService.create(request));
    }

    // --- 2. FITUR TAMPILAN DAFTAR DATA (Point 6) ---
    @GetMapping
    public ResponseEntity<List<PetResponse>> getAllPets() {
        return ResponseEntity.ok(petService.findAllByUserId());
    }

    // --- 3. FITUR TAMPILAN DETAIL DATA (Point 7) ---
    @GetMapping("/{id}")
    public ResponseEntity<PetResponse> getPetById(@PathVariable UUID id) {
        // Service sudah otomatis throw exception jika tidak ketemu/unauthorized
        PetResponse pet = petService.findById(id);
        return ResponseEntity.ok(pet);
    }

    // --- 4. FITUR UBAH DATA (Point 3) ---
    @PutMapping("/{id}")
    public ResponseEntity<PetResponse> updatePet(@PathVariable UUID id, @RequestBody PetRequest request) {
        return ResponseEntity.ok(petService.update(id, request));
    }

    // --- 5. FITUR HAPUS DATA (Point 5) ---
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePet(@PathVariable UUID id) {
        petService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // --- 6. FITUR UBAH DATA GAMBAR (Point 4) ---
    @PostMapping("/{id}/image")
    public ResponseEntity<PetResponse> uploadImage(@PathVariable UUID id, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(petService.uploadImage(id, file));
    }

    // --- 7. FITUR TAMPILAN CHART DATA (Point 8 - KRUSIAL) ---
    /**
     * Endpoint ini menyediakan paket lengkap:
     * 1. Data detail hewan
     * 2. List history kesehatan
     * 3. Data yang sudah diformat khusus untuk Chart.js (Frontend)
     */
    @GetMapping("/{id}/details")
    public ResponseEntity<Map<String, Object>> getPetDetailsWithChart(@PathVariable UUID id) {
        // A. Ambil Data Pet
        PetResponse pet = petService.findById(id);

        // B. Ambil Data History Kesehatan berdasarkan Pet ID
        // Pastikan Anda sudah membuat method findByPetId di HealthRecordRepository
        List<HealthRecord> records = healthRecordRepository.findByPetId(id);

        // C. Format Data untuk Chart (Sumbu X: Tanggal, Sumbu Y: Berat Badan)
        // Kita urutkan berdasarkan tanggal agar grafik garisnya benar (kiri ke kanan)
        List<HealthRecord> sortedRecords = records.stream()
                .sorted(Comparator.comparing(HealthRecord::getCheckupDate))
                .collect(Collectors.toList());

        List<String> chartLabels = sortedRecords.stream()
                .map(r -> r.getCheckupDate().toString())
                .collect(Collectors.toList());

        List<Double> chartData = sortedRecords.stream()
                .map(HealthRecord::getWeight)
                .collect(Collectors.toList());

        // D. Bungkus dalam Map
        Map<String, Object> response = new HashMap<>();
        response.put("pet", pet);              // Info Pet
        response.put("history", sortedRecords); // Tabel History
        response.put("chartLabels", chartLabels); // Array Tanggal (utk JS)
        response.put("chartData", chartData);     // Array Berat (utk JS)

        return ResponseEntity.ok(response);
    }
}