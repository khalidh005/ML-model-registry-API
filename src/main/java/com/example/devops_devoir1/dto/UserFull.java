package com.example.devops_devoir1.dto;

import com.example.devops_devoir1.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserFull {

    private String id;
    private String title;
    private String firstName;
    private String lastName;
    private String email;
    private String organization;
    private LocalDate dateOfBirth;
    private String registerDate;
    private String phone;
    private String picture;
    private LocationDto location;

    public static UserFull from(User u) {
        return new UserFull(
                u.getId(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getEmail(),
                u.getOrganization(), u.getDateOfBirth(), u.getRegisterDate(),
                u.getPhone(), u.getPicture(), LocationDto.from(u.getLocation()));
    }
}
