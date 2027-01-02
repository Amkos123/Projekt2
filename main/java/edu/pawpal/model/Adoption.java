package edu.pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Adoption {
    @BsonId
    ObjectId id;
    private String adoptionId;
    private ObjectId adopterId;
    private ObjectId animalId;
    private LocalDate adoptionDate;
    private String status;

    public Adoption() {
    }

    public Adoption(ObjectId id, String adoptionId, ObjectId adopterId, ObjectId animalId, LocalDate adoptionDate, String status) {
        this.id = id;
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
    public void setId(ObjectId id) {
        this.id = id;
    }
    public ObjectId getId() {
        return id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}




