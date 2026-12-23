package com.example.devops_devoir1.model;


import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Location {

    @Size(min = 5, max = 100)
    private String street;

    @Size(min = 2, max = 30)
    private String city;

    @Size(min = 2, max = 30)
    private String state;

    @Size(min = 2, max = 30)
    private String country;

    @Pattern(regexp = "[+-](0?\\d|1[0-4]):[0-5]\\d")
    private String timezone;


    @Override
    public String toString() {
        return "Location{" +
                "street='" + street + '\'' +
                ", city='" + city + '\'' +
                ", state=" + state +
                ", country='" + country + '\'' +
                ", timezone='" + timezone + '\'' +
                '}';
    }


}
