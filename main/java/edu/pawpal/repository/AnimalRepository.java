package edu.pawpal.repository;
import edu.pawpal.model.Animal;

import java.util.List;
import java.util.Optional;

public class AnimalRepository extends BaseRepository<Animal> {
    private static final String COLLECTION_NAME = "animals";

    public AnimalRepository() {
        super(COLLECTION_NAME, Animal.class);
    }
    public List<Animal> findBySpecies(String species) {
        return findByField("species", species);
    }

    public List<Animal> findByState(String state) {
        return findByField("state", state);
    }
    public List<Animal>findByType(String type) {
        return findByField("type", type);
    }
    public List<Animal> findByGender(String gender) {
        return findByField("gender", gender);
    }
    public List<Animal> findBySize(String size) {
        return findByField("size", size);
    }
    public List<Animal>findByName(String name) {
        return findByField("name", name);
    }
    public Optional<Animal> findByAnimalId(String animalId) {
        return findOneByField("animalId", animalId);
    }

}
