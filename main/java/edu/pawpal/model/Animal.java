package edu.pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Animal {
    @BsonId
     private ObjectId id;
    private String animalId;
    private String name;
    private LocalDate birthDate;
    private LocalDate dateOfArrival;
    private Gender gender;
    private String breed;
    private State state;
    private String size;
    private Double weight;
    private Boolean isVaccinated;
    private Type type;
    private Integer litersAquarium;
    private Boolean isNeutered;
    private String species;
    private CAGE cageType;

    public Animal(String animalId,String name,LocalDate birthDate,LocalDate dateOfArrival,
                  Gender gender,String breed,State state,String size,Double weight,Boolean isVaccinated,
                  Type type,Integer litersAquarium,Boolean isNeutered,String species,CAGE cageType) {
        this.animalId = animalId;
        this.birthDate = birthDate;
        this.dateOfArrival = dateOfArrival;
        this.gender = gender;
        this.name = name;
        this.cageType = cageType;
        this.breed = breed;
        this.state = state;
        this.size = size;
        this.weight = weight;
        this.isVaccinated = isVaccinated;
        this.type = type;
        this.litersAquarium = litersAquarium;
        this.isNeutered = isNeutered;
        this.species = species;
    }

    public Animal(){}

//seteri i geteri
    public void setId(ObjectId id) {
        this.id = id;
    }
    public ObjectId getId() {
        return id;
    }
    public String getAnimalId() { return animalId; }
    public void setAnimalId(String animalId) { this.animalId = animalId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public LocalDate getDateOfArrival() { return dateOfArrival; }
    public void setDateOfArrival(LocalDate dateOfArrival) { this.dateOfArrival = dateOfArrival; }

    public Gender getGender() { return gender; }
    public void setGender(Gender gender) { this.gender = gender; }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    public State getState() { return state; }
    public void setState(State state) { this.state = state; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }

    public Boolean getVaccinated() { return isVaccinated; }
    public void setVaccinated(Boolean vaccinated) { this.isVaccinated = vaccinated; }

    public Type getType() { return type; }
    public void setType(Type type) { this.type = type; }

    public Integer getLitersAquarium() { return litersAquarium; }
    public void setLitersAquarium(Integer litersAquarium) { this.litersAquarium = litersAquarium; }

    public Boolean getNeutered() { return isNeutered; }
    public void setNeutered(Boolean neutered) { this.isNeutered = neutered; }

    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }

    public CAGE getCageType() { return cageType; }
    public void setCageType(CAGE cageType) { this.cageType = cageType; }
}
