package org.pbo.pethealthrecord.app.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class PetResponse {
    
    private UUID id;
    private String name;
    private String species;
    private String breed;
    private String gender;
    private String dateOfBirth;
    private String imageUrl; // Field ini akan dikirim balik ke frontend untuk ditampilkan
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<Object> healthRecords; 

    public PetResponse() {
    }

    public PetResponse(UUID id, String name, String species, String breed, String gender, 
                       String dateOfBirth, String imageUrl, LocalDateTime createdAt, 
                       LocalDateTime updatedAt, List<Object> healthRecords) {
        this.id = id;
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.healthRecords = healthRecords;
    }

    // GETTERS & SETTERS
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<Object> getHealthRecords() { return healthRecords; }
    public void setHealthRecords(List<Object> healthRecords) { this.healthRecords = healthRecords; }
}