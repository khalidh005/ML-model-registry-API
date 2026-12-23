package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.dto.EvaluationCreate;
import com.example.devops_devoir1.dto.ListPreview;
import com.example.devops_devoir1.model.Evaluation;
import com.example.devops_devoir1.service.EvaluationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;

    @GetMapping("/evaluations")
    public ListPreview<Evaluation> getAll(
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(evaluationService.getAll(page, limit));
    }

    @GetMapping("/models/{id}/evaluations")
    public ListPreview<Evaluation> getEvaluationByModelId(
            @PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(evaluationService.getEvaluationByModelId(id, page, limit));
    }

    @GetMapping("/users/{id}/evaluations")
    public ListPreview<Evaluation> getEvaluationByAuthorId(
            @PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(100) int limit) {
        return ListPreview.of(evaluationService.getEvaluationByAuthorId(id, page, limit));
    }

    @PostMapping("/evaluations")
    @ResponseStatus(HttpStatus.CREATED)
    public Evaluation createEvaluation(@Valid @RequestBody EvaluationCreate evaluationCreate) {
        return evaluationService.createEvaluation(evaluationCreate);
    }

    @DeleteMapping("/evaluations/{id}")
    public String deleteEvaluation(@PathVariable @Pattern(regexp = "[A-Za-z0-9-]{1,36}") String id) {
        return evaluationService.deleteEvaluation(id);
    }
}
