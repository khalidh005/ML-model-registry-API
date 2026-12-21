package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.dao.EvaluationDao;
import com.example.devops_devoir1.dto.ModelCreate;
import com.example.devops_devoir1.model.Evaluation;
import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/models")
public class ModelController {

    @Autowired
    private ModelService modelService;

    @GetMapping
    public Page<Model> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return modelService.getAll(page, size);
    }

    @GetMapping("/owner/{id}")
    public Model getModelByOwnerId(@PathVariable Integer id, int page, int size) {
        return (Model) modelService.getModelByOwnerId(String.valueOf(id), page, size);
    }

    @GetMapping("/{tag}")
    public Model getModelByTag(@PathVariable String tag, int page, int size) {
        return (Model) modelService.getModelByTag(tag, page, size);
    }
    @GetMapping("/{id}")
    public Model getModelById(@PathVariable Integer id) {
        return modelService.getModelById(id);
    }

    @PostMapping
    public Model createAuthor(@RequestBody ModelCreate model) {
        return modelService.createModel(model);
    }

    @PutMapping("/{id}")
    public Model updateAuthor(@PathVariable int id, @RequestBody Model model) {
        return modelService.updateModel(id, model);
    }

    @DeleteMapping("/{id}")
    public void deleteAuthor(@PathVariable int id) {
        modelService.deleteModel(id);
    }

}
