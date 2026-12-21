package com.example.devops_devoir1.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;
import java.time.LocalDate;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Pattern(regexp = "mr|miss|dr|")
    private String title = "";

    @Size(min = 2, max = 50)
    private String firstName;

    @Size(min = 2, max = 50)
    private String lastName;

    @Email
    private String email;

    @Size(min = 2, max = 100)
    private String organization;

    @PastOrPresent
    private LocalDate dateOfBirth;

    private String registerDate;
    private String phone;

    @URL
    private String picture;

    @Embedded
    private Location location;


    public User(String title, String firstName, String lastName, String email,
                String organization, LocalDate dateOfBirth, String registerDate, String phone,
                String picture, Location location) {
        this.title = title;
        this.firstName = firstName;
        this.lastName = firstName;
        this.email = email;
        this.organization = organization;
        this.dateOfBirth = dateOfBirth;
        this.registerDate = registerDate;
        this.phone = phone;
        this.picture = picture;
        this.location = location;
    }

    @PrePersist
    public void onCreate() {
        if (title == null) title = "";
        registerDate = java.time.Instant.now().toString();
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", firstName=" + firstName +
                ", firstName='" + firstName + '\'' +
                ", email='" + email + '\'' +
                ", organization=" + organization +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", registerDate='" + registerDate + '\'' +
                ", dateOfBirth='" + phone + '\'' +
                ", registerDate='" + location + '\'' +
                '}';
    }
}