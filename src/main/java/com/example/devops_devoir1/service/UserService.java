package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.UserDao;
import com.example.devops_devoir1.dto.*;
import com.example.devops_devoir1.exception.BodyNotValidException;
import com.example.devops_devoir1.exception.ResourceNotFoundException;
import com.example.devops_devoir1.model.Location;
import com.example.devops_devoir1.model.User;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class UserService {


    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    @Transactional(readOnly = true)
    public ListResponse<UserPreview> findAll(int page, int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by(Sort.Direction.DESC, "registerDate"));
        return ListResponse.of(userDao.findAll(pageable), page, limit, UserPreview::from);
    }

    @Transactional(readOnly = true)
    public UserFull get(UUID id) {
        return UserFull.from(find(id));
    }

    @Transactional
    public UserFull create(UserCreate body) {
        if (userDao.existsByEmail(body.getEmail())) {
            throw new BodyNotValidException("email : cet email est déjà utilisé");
        }
        User user = new User();
        user.setTitle(body.getTitle() == null ? "" : body.getTitle());
        user.setFirstName(body.getFirstName());
        user.setLastName(body.getLastName());
        user.setEmail(body.getEmail());
        user.setOrganization(body.getOrganization());
        user.setDateOfBirth(body.getDateOfBirth());
        user.setPhone(body.getPhone());
        user.setPicture(body.getPicture());
        if (body.getLocation() != null) {
            Location location = new Location();
            body.getLocation().applyTo(location);
            user.setLocation(location);
        }
        return UserFull.from(userDao.save(user));
    }

    @Transactional
    public UserFull update(UUID id, UserUpdate body) {
        User user = find(id);
        if (body.getTitle() != null) user.setTitle(body.getTitle());
        if (body.getFirstName() != null) user.setFirstName(body.getFirstName());
        if (body.getLastName() != null) user.setLastName(body.getLastName());
        if (body.getOrganization() != null) user.setOrganization(body.getOrganization());
        if (body.getDateOfBirth() != null) user.setDateOfBirth(body.getDateOfBirth());
        if (body.getPhone() != null) user.setPhone(body.getPhone());
        if (body.getPicture() != null) user.setPicture(body.getPicture());
        if (body.getLocation() != null) {
            Location location = user.getLocation() != null ? user.getLocation() : new Location();
            body.getLocation().applyTo(location);
            user.setLocation(location);
        }
        return UserFull.from(userDao.save(user));
    }

    /** Supprime l'utilisateur ainsi que ses modèles et ses évaluations (cascade). */
    @Transactional
    public UUID delete(UUID id) {
        User user = find(id);
        userDao.delete(user);
        return id;
    }

    private User find(UUID id) {
        return userDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur " + id + " introuvable"));
    }
}
