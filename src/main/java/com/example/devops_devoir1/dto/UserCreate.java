package com.example.devops_devoir1.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class UserCreate {

    @Pattern(regexp = "mr|miss|dr|", message = "doit valoir mr, miss, dr ou vide")
    private String title;

    @NotBlank
    @Size(min = 2, max = 50)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 50)
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @Size(min = 2, max = 100)
    private String organization;

    @PastOrPresent
    private LocalDate dateOfBirth;

    private String phone;

    @URL
    private String picture;

    @Valid
    private LocationDto location;

    @JsonIgnore
    @AssertTrue(message = "dateOfBirth doit être postérieure au 01/01/1900")
    public boolean isDateOfBirthValid() {
        return dateOfBirth == null || !dateOfBirth.isBefore(LocalDate.of(1900, 1, 1));
    }
}
