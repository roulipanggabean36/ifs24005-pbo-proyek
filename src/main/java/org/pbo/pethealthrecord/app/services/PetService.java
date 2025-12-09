package org.pbo.pethealthrecord.app.services;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.pbo.pethealthrecord.app.configs.AuthContext;
import org.pbo.pethealthrecord.app.dto.PetRequest;
import org.pbo.pethealthrecord.app.dto.PetResponse;
import org.pbo.pethealthrecord.app.entities.Pet;
import org.pbo.pethealthrecord.app.repositories.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PetService {

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private FileStorageService fileStorageService;

    // --- HELPER: MAPPING MANUAL ---
    public PetResponse toResponse(Pet pet) {
        if (pet == null) return null;
        
        PetResponse response = new PetResponse();
        response.setId(pet.getId());
        response.setName(pet.getName());
        response.setSpecies(pet.getSpecies());
        response.setBreed(pet.getBreed());    
        response.setGender(pet.getGender());  
        response.setDateOfBirth(pet.getDateOfBirth()); 
        response.setImageUrl(pet.getImageUrl());
        
        return response;
    }

    // --- CRUD METHODS ---

    public PetResponse create(PetRequest request) {
        Pet pet = new Pet();
        pet.setName(request.getName());
        pet.setSpecies(request.getSpecies());
        pet.setBreed(request.getBreed());
        pet.setGender(request.getGender());
        pet.setDateOfBirth(request.getBirthDate());
        pet.setUserId(AuthContext.getUserId()); 
        
        Pet savedPet = petRepository.save(pet);
        return toResponse(savedPet);
    }

    public List<PetResponse> findAllByUserId() {
        UUID userId = AuthContext.getUserId();
        List<Pet> pets = petRepository.findAllByUserId(userId);
        return pets.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // PERBAIKAN UTAMA: Ubah return type jadi PetResponse dan tambahkan validasi manual
    public PetResponse findById(UUID id) {
        UUID userId = AuthContext.getUserId();
        
        // 1. Cari Pet berdasarkan ID saja dulu
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found"));

        // 2. Cek apakah Pet ini milik User yang login (Memperbaiki Test UnauthorizedAccess)
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized access");
        }

        return toResponse(pet);
    }

    public PetResponse update(UUID id, PetRequest request) {
        UUID userId = AuthContext.getUserId();
        
        // Gunakan logika yang sama: Cari -> Cek Owner
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found"));
        
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized access");
        }

        // Update field
        pet.setName(request.getName());
        pet.setSpecies(request.getSpecies());
        pet.setBreed(request.getBreed());
        pet.setGender(request.getGender());
        pet.setDateOfBirth(request.getBirthDate());
        
        Pet updatedPet = petRepository.save(pet);
        return toResponse(updatedPet);
    }

    public void delete(UUID id) {
        UUID userId = AuthContext.getUserId();
        
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found"));

        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized access");
        }
                
        petRepository.delete(pet);
    }

    public PetResponse uploadImage(UUID id, MultipartFile file) {
        UUID userId = AuthContext.getUserId();
        Pet pet = petRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pet not found"));

        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized access");
        }

        try {
            String imageUrl = fileStorageService.saveFile(file);
            pet.setImageUrl(imageUrl);
            Pet updatedPet = petRepository.save(pet);
            return toResponse(updatedPet);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image", e);
        }
    }
}