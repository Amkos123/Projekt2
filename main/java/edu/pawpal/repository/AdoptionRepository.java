package edu.pawpal.repository;

import edu.pawpal.model.Adoption;

import java.util.List;
import java.util.Optional;

public class AdoptionRepository  extends BaseRepository<Adoption> {
    private static final String COLLECTION_NAME = "adoptions";

    public AdoptionRepository() {
        super(COLLECTION_NAME, Adoption.class);
    }
public List<Adoption> findByAdopterId(String adopterId) {
        return findByField("adopterId", adopterId);
    }

    public List<Adoption> findByAnimalId(String animalId) {
        return findByField("animalId", animalId);
    }

    public List<Adoption> findByStatus(String status) {
        return findByField("status", status);
    }
    public List<Adoption> findByAdoptionDate(String adoptionDate) {
        return findByField("adoptionDate", adoptionDate);
    }
public Optional<Adoption> findByAdoptionId(String adoptionId) {
        return findOneByField("adoptionId", adoptionId);
    }
}
