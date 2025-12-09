package org.pbo.pethealthrecord.app.dto;

import java.util.UUID;

public class HealthRecordRequest {

    private UUID petId;
    private String recordDate; // Format: YYYY-MM-DD
    private Double weight;
    private String diagnosis;
    private String treatment;
    private String notes;
    private String vetName;
    private String description;
    private String nextAppointment; // Format: YYYY-MM-DD

    // --- GETTERS & SETTERS ---

    public UUID getPetId() { return petId; }
    public void setPetId(UUID petId) { this.petId = petId; }

    public String getRecordDate() { return recordDate; }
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
    public void setNextAppointment(String nextAppointment) { this.nextAppointment = nextAppointment; }
}