package org.pbo.pethealthrecord.app.dto;

import org.springframework.web.multipart.MultipartFile;

public class PetHealthForm {
    private String petName;
    private String petType;
    private Double weight;
    private String diagnosis;
    private String treatment;
    
    // Tipe data khusus untuk menangkap file upload
    private MultipartFile image;

    // --- MANUAL GETTER & SETTER ---
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }

    public String getPetType() { return petType; }
    public void setPetType(String petType) { this.petType = petType; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }

    public MultipartFile getImage() { return image; }
    public void setImage(MultipartFile image) { this.image = image; }
}