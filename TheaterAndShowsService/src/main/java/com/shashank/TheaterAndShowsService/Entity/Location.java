package com.shashank.TheaterAndShowsService.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int locationId;

    private String city;
    private String State;
    private int pinCode;

    public Location(int locationId , String city, String state, int pinCode) {
        this.locationId = locationId;
        this.city = city;
        State = state;
        this.pinCode = pinCode;
    }
}
