package com.example.devops_devoir1.dto.mapper;

import com.example.devops_devoir1.dto.UserPreview;
import com.example.devops_devoir1.model.User;

public interface UserMapper {

    static UserPreview toPreview(User u) {
        return new UserPreview(u.getId(), u.getTitle(), u.getFirstName(), u.getLastName(), u.getPicture());
    }
}
