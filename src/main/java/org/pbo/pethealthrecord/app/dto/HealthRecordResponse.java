package org.pbo.pethealthrecord.app.dto;

import java.time.LocalDate;
import java.util.UUID;

public class HealthRecordResponse {

    private UUID id;
    private UUID petId;
    private String recordDate;
    private Double weight;
    private String diagnosis;
    private String treatment;
    private String notes;
    private String vetName;
    private String description;
    private String nextAppointment;

    // --- GETTERS & SETTERS ---

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getPetId() { return petId; }
    public void setPetId(UUID petId) { this.petId = petId; }

    public String getRecordDate() { return recordDate; }
    // Service mengirim LocalDate, kita ubah ke String di sini atau di Service
    public void setRecordDate(LocalDate date) { 
        this.recordDate = date != null ? date.toString() : null; 
    }
    public void setRecordDate(String recordDate) { this.recordDate = recordDate; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getTreatment() { return treatment; }
    public void setTreatment(String treatment) { this.treatment = treatment; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getVetName() { return vetName; }
    public void setVetName(String vetName) { this.vetName = vetName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getNextAppointment() { return nextAppointment; }
    public void setNextAppointment(LocalDate date) {
        this.nextAppointment = date != null ? date.toString() : null;
    }
    public void setNextAppointment(String nextAppointment) { this.nextAppointment = nextAppointment; }
}