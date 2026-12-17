package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.model.Evaluation;
import com.example.devops_devoir1.service.EvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/evaluations")
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;

    // Liste : toutes les évaluations
    @GetMapping
    public Page<Evaluation> getAll(@RequestParam(defaultValue = "0") int page,
                                   @RequestParam(defaultValue = "10") int size) {
        return evaluationService.getAll(page, size);
    }

    // Liste par utilisateur
    @GetMapping("/user/{authorId}")
    public Page<Evaluation> getByAuthor(@PathVariable Integer authorId,
                                        @RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        return evaluationService.getByAuthor(authorId, page, size);
    }

    // Liste par modèle
    @GetMapping("/model/{modelId}")
    public Page<Evaluation> getByModel(@PathVariable Integer modelId,
                                       @RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size) {
        return evaluationService.getByModel(modelId, page, size);
    }

    // Création
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Evaluation create(@RequestBody Evaluation evaluation) {
        return evaluationService.createEvaluation(evaluation);
    }

    // Suppression
    @DeleteMapping("/{id}")
    public Integer delete(@PathVariable Integer id) {
        return evaluationService.deleteEvaluation(id);
    }
}