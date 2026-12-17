package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.EvaluationDao;
import com.example.devops_devoir1.model.Evaluation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;

@Service
public class EvaluationService {

    private final EvaluationDao evaluationDao;

    public EvaluationService(EvaluationDao evaluationDao) {
        this.evaluationDao = evaluationDao;
    }

    private Pageable byDate(int page, int size) {
        return PageRequest.of(page, size, Sort.by("publishDate").descending());
    }

    // Liste : évaluations triées par date de création, avec pagination.
    public Page<Evaluation> getAll(int page, int size) {
        return evaluationDao.findAll(byDate(page, size));
    }

    // Liste par modèle : évaluations d'un modèle, triées par date de création, avec pagination.
    public Page<Evaluation> getByModel(Integer modelId, int page, int size) {
        return evaluationDao.findByModelId(modelId, byDate(page, size));
    }

    // Liste par utilisateur : évaluations publiées par un utilisateur, triées par date de création, avec pagination.
    public Page<Evaluation> getByAuthor(Integer authorId, int page, int size) {
        return evaluationDao.findByAuthorId(authorId, byDate(page, size));
    }

    // Création : retourne l'évaluation créée. author, model, metric et value sont obligatoires.
    public Evaluation createEvaluation(Evaluation evaluation) {
        checkRequired(evaluation);
        evaluation.setId(null); // l'id sera généré
        evaluation.setPublishDate(LocalDateTime.now().toString());
        return evaluationDao.save(evaluation);
    }

    // Suppression : retourne l'id de l'évaluation supprimée.
    public Integer deleteEvaluation(Integer id) {
        Evaluation evaluation = evaluationDao.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evaluation not found"));
        evaluationDao.delete(evaluation);
        return id;
    }

    // Vérifie les champs obligatoires
    private void checkRequired(Evaluation e) {
        if (e.getAuthor() == null || e.getModel() == null
                || e.getMetric() == null || e.getMetric().isBlank()
                || e.getValue() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "author, model, metric and value are required");
        }
    }
}