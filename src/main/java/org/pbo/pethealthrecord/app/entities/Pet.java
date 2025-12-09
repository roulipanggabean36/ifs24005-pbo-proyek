package org.pbo.pethealthrecord.app.entities;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "pets")
@EntityListeners(AuditingEntityListener.class) // Penting untuk otomatis isi tanggal
public class Pet {

    // 1. Mandatory Attribute: ID
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    // 2. Mandatory Attribute: UserID
    @Column(nullable = false)
    private UUID userId;

    // 3. Mandatory Attribute: CreatedAt
    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // 4. Mandatory Attribute: UpdatedAt
    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // 5. Atribut Tambahan
    @Column(nullable = false)
    private String name;

    // 6. Atribut Tambahan
    private String species; // Cat, Dog, etc.

    // 7. Atribut Tambahan
    private String breed;

    // 8. Atribut Tambahan
    private String gender;

    // 9. Atribut Tambahan
    private String dateOfBirth;

    // 10. Atribut Tambahan (Fitur Ubah Gambar)
    private String imageUrl;

    // Relasi ke HealthRecord (untuk fitur Chart & Detail)
    @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<HealthRecord> healthRecords;

    // --- GETTERS AND SETTERS ---
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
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
    public List<HealthRecord> getHealthRecords() { return healthRecords; }
    public void setHealthRecords(List<HealthRecord> healthRecords) { this.healthRecords = healthRecords; }
}