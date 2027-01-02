package edu.pawpal.repository;

import edu.pawpal.model.Adopter;

import java.util.List;
import java.util.Optional;

public class AdopterRepository extends BaseRepository<Adopter> {
    private static final String COLLECTION_NAME = "adopters";

    public AdopterRepository() {
        super(COLLECTION_NAME, Adopter.class);
    }
public List<Adopter> findByFirstName(String firstName) {
        return findByField("firstName", firstName);
    }

    public List<Adopter> findByLastName(String lastName) {
        return findByField("lastName", lastName);
    }

    public List<Adopter> findByCity(String city) {
        return findByField("city", city);
    }
    public List<Adopter> findByHousingType(String housingType) {
        return findByField("housingType", housingType);
    }
public Optional<Adopter> findByAdopterId(String adopterId) {
        return findOneByField("adopterId", adopterId);
    }


}
