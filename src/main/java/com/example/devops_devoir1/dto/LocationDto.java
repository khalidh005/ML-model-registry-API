package com.example.devops_devoir1.dto;

import com.example.devops_devoir1.model.Location;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LocationDto {

    @Size(min = 5, max = 100)
    private String street;

    @Size(min = 2, max = 30)
    private String city;

    @Size(min = 2, max = 30)
    private String state;

    @Size(min = 2, max = 30)
    private String country;

    @Pattern(regexp = "^[+-]?\\d{1,2}:\\d{2}$", message = "fuseau invalide (ex. +7:00, -1:00)")
    private String timezone;

    public static LocationDto from(Location l) {
        if (l == null) {
            return null;
        }
        return new LocationDto(l.getStreet(), l.getCity(), l.getState(), l.getCountry(), l.getTimezone());
    }

    /** Copie uniquement les champs non nuls vers l'entité. */
    public void applyTo(Location target) {
        if (street != null) target.setStreet(street);
        if (city != null) target.setCity(city);
        if (state != null) target.setState(state);
        if (country != null) target.setCountry(country);
        if (timezone != null) target.setTimezone(timezone);
    }
}
