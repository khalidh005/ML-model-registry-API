package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.ModelDao;
import com.example.devops_devoir1.dto.ModelCreate;
import com.example.devops_devoir1.model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
@Transactional
public class ModelService {

    @Autowired private ModelDao modelDao;


    private Pageable byDate(int page, int size) {
        return PageRequest.of(page, size, Sort.by("publishDate").descending());
    }

    // Liste : modèles triés par date de publication, avec pagination.
    public Page<Model> getAll(int page, int size) {
        return modelDao.findAll(byDate(page, size));
    }

    // Liste par utilisateur : modèles d'un utilisateur, triés par date de publication, avec pagination.
    public Page<Model> getModelByOwnerId(String ownerId, int page, int size) {
        return modelDao.findByOwnerId(ownerId, byDate(page, size));
    }

    // Liste par tag : modèles associés à un tag, triés par date de publication, avec pagination.
    public Page<Model> getModelByTag(String tag, int page, int size) {
        return modelDao.findByTagsContaining(tag, byDate(page, size));
    }

    // Consultation : données complètes d'un modèle par son id.
    public Model getModelById(Integer id) {
        return modelDao.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Model not found"));
    }

    // Création : retourne le modèle créé. owner, name, framework et version sont obligatoires.
    public Model createModel(ModelCreate model) {
        if (model.getOwner() == null) {
            throw badRequest("owner is required");
        }
        checkRequired(model);
        return modelDao.save(new Model(model));
    }

    // Mise à jour : retourne le modèle mis à jour. La modification de owner est interdite.
    @Transactional
    public Model updateModel(Integer id, Model model) {
        Model existing = getModelById(id);
        if (model.getOwner() != null &&
                !Objects.equals(model.getOwner().getId(), existing.getOwner().getId())) {
            throw badRequest("owner cannot be modified");
        }
        checkRequired(model);
        existing.setName(model.getName());
        existing.setDescription(model.getDescription());
        existing.setFramework(model.getFramework());
        existing.setVersion(model.getVersion());
        existing.setArtifactUrl(model.getArtifactUrl());
        existing.setTags(model.getTags());
        return modelDao.save(existing);
    }

    // Suppression : retourne l'id du modèle supprimé.
    public Integer deleteModel(Integer id) {
        modelDao.delete(getModelById(id));
        return id;
    }

    private void checkRequired(ModelCreate m) {
        if (isBlank(m.getName()) || isBlank(m.getFramework()) || isBlank(m.getVersion())) {
            throw badRequest("name, framework and version are required");
        }
    }

    private void checkRequired(Model m) {
        if (isBlank(m.getName()) || isBlank(m.getFramework()) || isBlank(m.getVersion())) {
            throw badRequest("name, framework and version are required");
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private ResponseStatusException badRequest(String message) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, message);
    }
}