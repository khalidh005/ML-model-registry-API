package com.example.devops_devoir1.controller;

import com.example.devops_devoir1.model.Model;
import com.example.devops_devoir1.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/models")
public class ModelController {

    @Autowired
    private ModelService modelService;

    // Liste : tous les modèles
    @GetMapping
    public Page<Model> getAll(@RequestParam(defaultValue = "0") int page,
                              @RequestParam(defaultValue = "10") int size) {
        return modelService.getAll(page, size);
    }

    // Liste par utilisateur
    @GetMapping("/user/{ownerId}")
    public Page<Model> getByUser(@PathVariable Integer ownerId,
                                 @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) {
        return modelService.getByUser(ownerId, page, size);
    }

    // Liste par tag
    @GetMapping("/tag/{tag}")
    public Page<Model> getByTag(@PathVariable String tag,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size) {
        return modelService.getByTag(tag, page, size);
    }

    // Consultation
    @GetMapping("/{id}")
    public Model getById(@PathVariable Integer id) {
        return modelService.getModelById(id);
    }

    // Création
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Model create(@RequestBody Model model) {
        return modelService.createModel(model);
    }

    // Mise à jour
    @PutMapping("/{id}")
    public Model update(@PathVariable Integer id, @RequestBody Model model) {
        return modelService.updateModel(id, model);
    }

    // Suppression
    @DeleteMapping("/{id}")
    public Integer delete(@PathVariable Integer id) {
        return modelService.deleteModel(id);
    }
}