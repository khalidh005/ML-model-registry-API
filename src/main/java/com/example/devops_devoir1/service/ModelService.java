package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.EvaluationDao;
import com.example.devops_devoir1.dao.ModelDao;
import com.example.devops_devoir1.dao.UserDao;
import com.example.devops_devoir1.dto.ModelCreate;
import com.example.devops_devoir1.exception.BodyNotValidException;
import com.example.devops_devoir1.exception.ResourceNotFoundException;
import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

@Service
@Transactional
public class ModelService {

    @Autowired private ModelDao modelDao;
    @Autowired private UserDao userDao;
    @Autowired private EvaluationDao evaluationDao;

    private Pageable byDate(int page, int limit) {
        return PageRequest.of(page, limit, Sort.by("publishDate").descending());
    }

    // Liste : modèles triés par date de publication, avec pagination.
    public Page<Model> getAll(int page, int limit) {
        return modelDao.findAll(byDate(page, limit));
    }

    // Liste par utilisateur : modèles d'un utilisateur, triés par date de publication, avec pagination.
    public Page<Model> getModelByOwnerId(String ownerId, int page, int limit) {
        if (!userDao.existsById(ownerId)) {
            throw new ResourceNotFoundException("User not found");
        }
        return modelDao.findByOwnerId(ownerId, byDate(page, limit));
    }

    // Liste par tag : modèles associés à un tag, triés par date de publication, avec pagination.
    public Page<Model> getModelByTag(String tag, int page, int limit) {
        return modelDao.findByTagsContaining(tag, byDate(page, limit));
    }

    // Liste des tags.
    public Page<String> getTags(int page, int limit) {
        return modelDao.findAllTags(PageRequest.of(page, limit));
    }

    // Consultation : données complètes d'un modèle par son id.
    public Model getModelById(String id) {
        return modelDao.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Model not found"));
    }

    // Création : retourne le modèle créé. owner, name, framework et version sont obligatoires.
    public Model createModel(ModelCreate model) {
        if (model.getOwner() == null || isBlank(model.getName())
                || isBlank(model.getFramework()) || isBlank(model.getVersion())) {
            throw new BodyNotValidException("owner, name, framework and version are required");
        }
        User owner = userDao.findById(model.getOwner()).orElseThrow(
                () -> new BodyNotValidException("owner does not exist"));
        return modelDao.save(new Model(model, owner));
    }

    // Mise à jour : seuls les champs envoyés sont modifiés. La modification de owner est interdite.
    public Model updateModel(String id, ModelCreate model) {
        Model existing = getModelById(id);
        if (model.getOwner() != null) {
            throw new BodyNotValidException("owner cannot be modified");
        }
        if (model.getName() != null) existing.setName(model.getName());
        if (model.getDescription() != null) existing.setDescription(model.getDescription());
        if (model.getFramework() != null) existing.setFramework(model.getFramework());
        if (model.getVersion() != null) existing.setVersion(model.getVersion());
        if (model.getArtifactUrl() != null) existing.setArtifactUrl(model.getArtifactUrl());
        if (model.getDownloads() != null) existing.setDownloads(model.getDownloads());
        if (model.getTags() != null) existing.setTags(new ArrayList<>(model.getTags()));
        return modelDao.save(existing);
    }

    // Suppression : supprime aussi les évaluations du modèle et retourne son id.
    public String deleteModel(String id) {
        Model model = getModelById(id);
        evaluationDao.deleteByModel(id);
        modelDao.delete(model);
        return id;
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}
