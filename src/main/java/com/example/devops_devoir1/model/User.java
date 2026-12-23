package com.example.devops_devoir1.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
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
    private String title;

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

    @Column(updatable = false)
    private String registerDate;
    private String phone;

    @URL
    private String picture;

    @Valid
    @Embedded
    private Location location;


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
