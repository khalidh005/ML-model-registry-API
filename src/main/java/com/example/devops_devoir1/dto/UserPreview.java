package com.example.devops_devoir1.dto;

import com.example.devops_devoir1.model.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserPreview {

    private String id;
    private String title;
    private String firstName;
    private String lastName;
    private String picture;


    public static UserPreview from(User u) {
        return new UserPreview(u.getId(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getPicture());
    }
}
