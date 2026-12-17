package com.example.devops_devoir1.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotNull
    @Pattern(regexp = "mr|miss|dr|")
    private String title = "";

    @NotBlank
    @Size(min = 2, max = 50)
    private String firstName;

    @NotBlank
    @Size(min = 2, max = 50)
    private String lastName;

    @NotBlank
    @Email
    @Column(unique = true)
    private String email;

    @Size(min = 2, max = 100)
    private String organization;

    @PastOrPresent
    private LocalDate dateOfBirth;

    @Column(updatable = false)
    private String registerDate;

    private String phone;

    @URL
    private String picture;

    @Valid
    @Embedded
    private Location location;

    public User() {}

    public User(String id, String title, String firstName, String lastName, String email, String organization, LocalDate dateOfBirth, String registerDate, String phone, String picture, Location location) {
        this.id = id;
        this.title = title;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.organization = organization;
        this.dateOfBirth = dateOfBirth;
        this.registerDate = registerDate;
        this.phone = phone;
        this.picture = picture;
        this.location = location;
    }

    public User(String title, String firstName, String lastName, String email, String organization, LocalDate dateOfBirth, String registerDate, String phone, String picture, Location location) {
        this.title = title;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.organization = organization;
        this.dateOfBirth = dateOfBirth;
        this.registerDate = registerDate;
        this.phone = phone;
        this.picture = picture;
        this.location = location;
    }

    @JsonIgnore
    @AssertTrue(message = "dateOfBirth must be on or after 1900-01-01")
    public boolean isDateOfBirthAfter1900() {
        return dateOfBirth == null || !dateOfBirth.isBefore(LocalDate.of(1900, 1, 1));
    }

    @PrePersist
    public void generateRegisterDate() {
        if (registerDate == null) {
            registerDate = Instant.now().toString();
        }
    }
}