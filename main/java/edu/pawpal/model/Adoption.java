package edu.pawpal.model;

import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Adoption {
    private String adoptionId;
    private ObjectId adopterId;
    private ObjectId animalId;
    private LocalDate adoptionDate;
    private String status;

    public Adoption() {
    }

    public Adoption(String adoptionId, ObjectId adopterId, ObjectId animalId, LocalDate adoptionDate, String status) {
        this.adoptionId = adoptionId;
        this.adopterId = adopterId;
        this.animalId = animalId;
        this.adoptionDate = adoptionDate;
        this.status = status;
    }

    public String getAdoptionId() {
        return adoptionId;
    }

    public void setAdoptionId(String adoptionId) {
        this.adoptionId = adoptionId;
    }

    public ObjectId getAdopterId() {
        return adopterId;
    }

    public void setAdopterId(ObjectId adopterId) {
        this.adopterId = adopterId;
    }

    public ObjectId getAnimalId() {
        return animalId;
    }

    public void setAnimalId(ObjectId animalId) {
        this.animalId = animalId;
    }

    public LocalDate getAdoptionDate() {
        return adoptionDate;
    }

    public void setAdoptionDate(LocalDate adoptionDate) {
        this.adoptionDate = adoptionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}




