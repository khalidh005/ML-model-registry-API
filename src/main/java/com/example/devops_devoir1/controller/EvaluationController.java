package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.dto.EvaluationCreate;
import com.example.devops_devoir1.dto.ModelCreate;
import com.example.devops_devoir1.model.Evaluation;
import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.service.EvaluationService;
import com.example.devops_devoir1.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/evaluations")
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;


    @GetMapping
    public Page<Evaluation> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return evaluationService.getAll(page, size);
    }

    @GetMapping("/owner/{id}")
    public Evaluation getEvaluationByModelId(@PathVariable Integer id, int page, int size) {
        return (Evaluation) evaluationService.getEvaluationByModelId(id, page, size);
    }

    @GetMapping("/{tag}")
    public Evaluation getEvaluationByAuthorId(@PathVariable Integer id, int page, int size) {
        return (Evaluation) evaluationService.getEvaluationByAuthorId(id, page, size);
    }

    @PostMapping
    public Evaluation createEvaluation(@RequestBody EvaluationCreate evaluationCreate) {
        return evaluationService.createEvaluation(evaluationCreate);
    }


    @DeleteMapping("/{id}")
    public void deleteAuthor(@PathVariable int id) {
        evaluationService.deleteEvaluation(id);
    }


}