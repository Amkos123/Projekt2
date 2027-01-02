package edu.pawpal.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Adopter {
    @BsonId
    ObjectId id;
    private String adopterId;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String address;
    private String city;
    private LocalDate birthDate;
    private HousingType housingType;
    private Boolean hasYard;
    private Boolean hasOtherPets;
    private String note;

//prazan konstukor

    public Adopter() {
    }

    //konstuktor sa parametrima
    public Adopter(ObjectId id, String adopterId, String firstName, String lastName, String phone, String email,
                   String address, String city, LocalDate birthDate, HousingType housingType,
                   Boolean hasYard, Boolean hasOtherPets, String note) {
        this.id = id;
        this.adopterId = adopterId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.city = city;
        this.birthDate = birthDate;
        this.housingType = housingType;
        this.hasYard = hasYard;
        this.hasOtherPets = hasOtherPets;
        this.note = note;
    }

    //seteri i geteri
    public String getAdopterId() {
        return adopterId;
    }

    public void setAdopterId(String adopterId) {
        this.adopterId = adopterId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public HousingType getHousingType() {
        return housingType;
    }

    public void setHousingType(HousingType housingType) {
        this.housingType = housingType;
    }

    public Boolean getHasYard() {
        return hasYard;
    }

    public void setHasYard(Boolean hasYard) {
        this.hasYard = hasYard;
    }

    public Boolean getHasOtherPets() {
        return hasOtherPets;

    }

    public void setId(ObjectId id) {
        this.id = id;

    }
    public ObjectId getId() {
        return id;
    }

    public void setHasOtherPets(Boolean hasOtherPets) {
        this.hasOtherPets = hasOtherPets;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

}