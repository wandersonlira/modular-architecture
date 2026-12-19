package com.example.client.core.value_objects;

import java.util.Objects;

public final class Address {

    private final String street;
    private final String houseNumber;
    private final String district;
    private final String city;
    private final String state;


    public Address(String street, String houseNumber, String district, String city, String state) {
        this.street = street;
        this.houseNumber = houseNumber;
        this.district = district;
        this.city = city;
        this.state = state;
    }


    public String getStreet() { return street; }
    public String getHouseNumber() { return houseNumber; }
    public String getDistrict() { return district; }
    public String getCity() { return city; }
    public String getState() { return state; }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(street, address.street) && Objects.equals(houseNumber, address.houseNumber) && Objects.equals(district, address.district) && Objects.equals(city, address.city) && Objects.equals(state, address.state);
    }

    @Override
    public int hashCode() {
        return Objects.hash(street, houseNumber, district, city, state);
    }
}
