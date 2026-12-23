package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.EvaluationDao;
import com.example.devops_devoir1.dao.ModelDao;
import com.example.devops_devoir1.dao.UserDao;
import com.example.devops_devoir1.exception.BodyNotValidException;
import com.example.devops_devoir1.exception.ResourceNotFoundException;
import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
public class UserService {

    @Autowired private UserDao userDao;
    @Autowired private ModelDao modelDao;
    @Autowired private EvaluationDao evaluationDao;

    private Pageable byDate(int page, int limit) {
        return PageRequest.of(page, limit, Sort.by("registerDate").descending());
    }

    // Liste : utilisateurs triés par date d'inscription, avec pagination.
    public Page<User> getAll(int page, int limit) {
        return userDao.findAll(byDate(page, limit));
    }

    // Consultation : données complètes d'un utilisateur par son id.
    public User getUserById(String id) {
        return userDao.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("User not found"));
    }

    // Création : retourne l'utilisateur créé. firstName, lastName et email sont obligatoires.
    public User createUser(User user) {
        checkRequired(user);
        checkDateOfBirth(user);
        if (userDao.existsByEmail(user.getEmail())) {
            throw new BodyNotValidException("email already used");
        }
        user.setId(null);
        return userDao.save(user);
    }

    // Mise à jour : seuls les champs envoyés sont modifiés. La modification de email est interdite.
    public User updateUser(String id, User user) {
        User existing = getUserById(id);
        if (user.getEmail() != null) {
            throw new BodyNotValidException("email cannot be modified");
        }
        checkDateOfBirth(user);
        if (user.getTitle() != null) existing.setTitle(user.getTitle());
        if (user.getFirstName() != null) existing.setFirstName(user.getFirstName());
        if (user.getLastName() != null) existing.setLastName(user.getLastName());
        if (user.getOrganization() != null) existing.setOrganization(user.getOrganization());
        if (user.getDateOfBirth() != null) existing.setDateOfBirth(user.getDateOfBirth());
        if (user.getPhone() != null) existing.setPhone(user.getPhone());
        if (user.getPicture() != null) existing.setPicture(user.getPicture());
        if (user.getLocation() != null) existing.setLocation(user.getLocation());
        return userDao.save(existing);
    }

    // Suppression : ses modèles et évaluations sont supprimés avec lui.
    public String deleteUser(String id) {
        User user = getUserById(id);
        for (Model model : modelDao.findByOwnerId(id, Pageable.unpaged())) {
            evaluationDao.deleteByModel(model.getId());
            modelDao.delete(model);
        }
        evaluationDao.deleteByAuthorId(id);
        userDao.delete(user);
        return id;
    }

    private void checkRequired(User u) {
        if (isBlank(u.getFirstName()) || isBlank(u.getLastName()) || isBlank(u.getEmail())) {
            throw new BodyNotValidException("firstName, lastName and email are required");
        }
    }

    private void checkDateOfBirth(User u) {
        if (u.getDateOfBirth() != null && u.getDateOfBirth().isBefore(LocalDate.of(1900, 1, 1))) {
            throw new BodyNotValidException("dateOfBirth must be after 01/01/1900");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
