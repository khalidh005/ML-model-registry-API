package com.example.devops_devoir1.service;

import com.example.devops_devoir1.dao.EvaluationDao;
import com.example.devops_devoir1.dao.ModelDao;
import com.example.devops_devoir1.dao.UserDao;
import com.example.devops_devoir1.dto.EvaluationCreate;
import com.example.devops_devoir1.exception.BodyNotValidException;
import com.example.devops_devoir1.exception.ResourceNotFoundException;
import com.example.devops_devoir1.model.Evaluation;
import com.example.devops_devoir1.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EvaluationService {

    @Autowired private EvaluationDao evaluationDao;
    @Autowired private ModelDao modelDao;
    @Autowired private UserDao userDao;

    private Pageable byDate(int page, int limit) {
        return PageRequest.of(page, limit, Sort.by("publishDate").descending());
    }

    // Liste : évaluations triées par date de création, avec pagination.
    public Page<Evaluation> getAll(int page, int limit) {
        return evaluationDao.findAll(byDate(page, limit));
    }

    // Liste par modèle : évaluations d'un modèle, triées par date de création, avec pagination.
    public Page<Evaluation> getEvaluationByModelId(String modelId, int page, int limit) {
        if (!modelDao.existsById(modelId)) {
            throw new ResourceNotFoundException("Model not found");
        }
        return evaluationDao.findByModel(modelId, byDate(page, limit));
    }

    // Liste par utilisateur : évaluations publiées par un utilisateur, triées par date de création, avec pagination.
    public Page<Evaluation> getEvaluationByAuthorId(String authorId, int page, int limit) {
        if (!userDao.existsById(authorId)) {
            throw new ResourceNotFoundException("User not found");
        }
        return evaluationDao.findByAuthorId(authorId, byDate(page, limit));
    }

    // Création : retourne l'évaluation créée. author, model, metric et value sont obligatoires.
    public Evaluation createEvaluation(EvaluationCreate evaluation) {
        checkRequired(evaluation);
        User author = userDao.findById(evaluation.getAuthor()).orElseThrow(
                () -> new BodyNotValidException("author does not exist"));
        if (!modelDao.existsById(evaluation.getModel())) {
            throw new BodyNotValidException("model does not exist");
        }
        return evaluationDao.save(new Evaluation(evaluation, author));
    }

    // Suppression : retourne l'id de l'évaluation supprimée.
    public String deleteEvaluation(String id) {
        Evaluation evaluation = evaluationDao.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Evaluation not found"));
        evaluationDao.delete(evaluation);
        return id;
    }

    // Vérifie les champs obligatoires et la valeur selon la métrique
    private void checkRequired(EvaluationCreate e) {
        if (e.getAuthor() == null || e.getModel() == null
                || e.getMetric() == null || e.getValue() == null) {
            throw new BodyNotValidException("author, model, metric and value are required");
        }
        if (e.getMetric().matches("accuracy|f1|auc") && e.getValue() > 1) {
            throw new BodyNotValidException("value must be between 0 and 1 for " + e.getMetric());
        }
    }
}
