package org.pbo.pethealthrecord.app.dto;

public class PetRequest {

    private String name;
    private String species;
    private String breed;
    private String birthDate; // String sesuai permintaan Test
    private String gender;

    // 1. Constructor Kosong (NoArgsConstructor)
    public PetRequest() {
    }

    // 2. Constructor Lengkap (AllArgsConstructor)
    public PetRequest(String name, String species, String breed, String birthDate, String gender) {
        this.name = name;
        this.species = species;
        this.breed = breed;
        this.birthDate = birthDate;
        this.gender = gender;
    }

    // 3. Getter dan Setter Manual (Pengganti @Data)

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}