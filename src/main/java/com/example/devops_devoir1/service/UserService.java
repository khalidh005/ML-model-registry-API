package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.UserDao;
import com.example.devops_devoir1.dto.*;
import com.example.devops_devoir1.exception.BodyNotValidException;
import com.example.devops_devoir1.exception.ResourceNotFoundException;
import com.example.devops_devoir1.model.Location;
import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;
import java.util.UUID;

@Service
@Transactional
public class UserService {

    @Autowired private UserDao userDao;

    private Pageable byDate(int page, int size) {
        return PageRequest.of(page, size, Sort.by("publishDate").descending());
    }

    // Liste : utilisateurs triés par date d'inscription, avec pagination.
    public Page<User> getAll(int page, int size) {

        return userDao.findAll(byDate(page, size));
    }


    // Consultation : données complètes d'un utilisateur par son id.
    public User getUserById(Integer id) {
        return (User) userDao.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Model not found"));
    }

    // Création : retourne l'utilisateur créé. firstName, lastName et email sont obligatoires.
    public User createUser(User user) {
        if (user.getId() == null) {
            throw badRequest("id is required");
        }
        checkRequired(user);
        user.setId(null);
        return userDao.save(user);
    }

    // Mise à jour : retourne  l'utilisateur mis à jour. La modification de email est interdite.
    @Transactional
    public User updateUser(Integer id, User user) {
        User existing = getUserById(id);
        if (user.getId() != null &&
                !Objects.equals(user.getId(), existing.getId())) {
            throw badRequest("owner cannot be modified");
        }
        checkRequired(user);
        existing.setTitle(user.getTitle());
        existing.setFirstName(user.getFirstName());
        existing.setLastName(user.getLastName());
        existing.setOrganization(user.getOrganization());
        existing.setDateOfBirth(user.getDateOfBirth());
        existing.setRegisterDate(user.getRegisterDate());
        existing.setPhone(user.getPhone());
        existing.setPicture(user.getPicture());
    }

    // Suppression : retourne l'id de l'utilisateur supprimé.
    public Integer deleteUser(Integer id) {
        userDao.delete(getUserById(id));
        return id;
    }

    private void checkRequired(User u) {
        if (isBlank(u.getFirstName()) || isBlank(u.getLastName()) || isBlank(u.getEmail())) {
            throw badRequest("firstname, lastname and email are required");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}
