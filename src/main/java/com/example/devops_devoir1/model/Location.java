package com.example.devops_devoir1.model;


import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Location {


    private String street;
    private String city;
    private String state;
    private String country;
    private String timezone;

}
