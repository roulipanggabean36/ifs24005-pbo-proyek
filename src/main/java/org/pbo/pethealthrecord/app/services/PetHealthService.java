package org.pbo.pethealthrecord.app.services;

import org.pbo.pethealthrecord.app.dto.PetHealthForm;
import org.pbo.pethealthrecord.app.entities.PetHealth;
import org.pbo.pethealthrecord.app.repositories.PetHealthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class PetHealthService {
    @Autowired private PetHealthRepository repo;
    @Autowired private FileStorageService storage;

    public List<PetHealth> getAll(UUID userId) {
        return repo.findByUserId(userId);
    }

    public PetHealth getById(UUID id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Data tidak ditemukan"));
    }

    // CREATE
    public void save(PetHealthForm form, UUID userId) {
        PetHealth p = new PetHealth();
        p.setUserId(userId);
        // Manual Setter
        p.setPetName(form.getPetName());
        p.setPetType(form.getPetType());
        p.setWeight(form.getWeight());
        p.setDiagnosis(form.getDiagnosis());
        p.setTreatment(form.getTreatment());
        
        // Cek apakah ada gambar yang diupload
        if(form.getImage() != null && !form.getImage().isEmpty()) {
            String path = storage.store(form.getImage());
            p.setImagePath(path);
        }
        repo.save(p);
    }

    // UPDATE
    public void update(UUID id, PetHealthForm form) {
        PetHealth p = getById(id);
        // Update data text
        p.setPetName(form.getPetName());
        p.setPetType(form.getPetType());
        p.setWeight(form.getWeight());
        p.setDiagnosis(form.getDiagnosis());
        p.setTreatment(form.getTreatment());
        
        // Update gambar HANYA jika user upload file baru
        if(form.getImage() != null && !form.getImage().isEmpty()) {
            String path = storage.store(form.getImage());
            p.setImagePath(path);
        }
        repo.save(p);
    }

    // DELETE
    public void delete(UUID id) {
        repo.deleteById(id);
    }
}